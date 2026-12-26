package cf;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qe implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qe f4705a = new qe();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f4706b = q7.f4673b;

    public static final void d(String str) throws sc {
        throw new sc("UNKNOWN_INSTALL_FORMAT", str, wf.u.f35061a);
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Cleanroom layout changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f4706b;
    }

    @Override // cf.r7
    public final pi c(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        q0 q0Var = q0.f4646a;
        File file = new File(root, ".mchost-cleanroom.json");
        boolean zIsFile = file.isFile();
        wf.u uVar = wf.u.f35061a;
        if (!zIsFile || file.length() > 4096) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "Cleanroom installation record missing.", uVar);
        }
        JSONObject jSONObject = new JSONObject(hg.l.A(file));
        String strOptString = jSONObject.optString("forge");
        if (kotlin.jvm.internal.m.a(jSONObject.optString("cleanroom"), "0.7.12-alpha") && kotlin.jvm.internal.m.a(jSONObject.optString("minecraft"), "1.12.2")) {
            kotlin.jvm.internal.m.c(strOptString);
            if (q0.b(strOptString)) {
                File file2 = new File(root, "libraries/com/cleanroommc/cleanroom/0.7.12-alpha/unix_args.txt");
                if (!file2.isFile() || file2.length() > 65536) {
                    d("Missing Cleanroom launch metadata.");
                    throw null;
                }
                sg.i iVar = ze.f5435a;
                ArrayList arrayListC = ze.c(hg.l.A(file2));
                if (arrayListC.size() == 5) {
                    int i4 = 0;
                    if (kotlin.jvm.internal.m.a(arrayListC.get(0), "-cp") && kotlin.jvm.internal.m.a(arrayListC.get(2), "top.outlands.foundation.boot.Foundation") && kotlin.jvm.internal.m.a(arrayListC.get(3), "--tweakClass") && kotlin.jvm.internal.m.a(arrayListC.get(4), "net.minecraftforge.fml.common.launcher.FMLServerTweaker")) {
                        List listG0 = sg.k.G0((CharSequence) arrayListC.get(1), new char[]{':'}, 6);
                        if (listG0.isEmpty() || listG0.size() > 512 || wf.m.S0(listG0).size() != listG0.size()) {
                            d("Invalid Cleanroom classpath.");
                            throw null;
                        }
                        if (!kotlin.jvm.internal.m.a(wf.m.k0(listG0), "libraries/com/cleanroommc/cleanroom/0.7.12-alpha/cleanroom-0.7.12-alpha-universal.jar")) {
                            d("Unexpected Cleanroom loader library.");
                            throw null;
                        }
                        Iterator it = listG0.iterator();
                        while (it.hasNext()) {
                            ze.e(root, (String) it.next());
                        }
                        File file3 = new File(root, "user_jvm_args.txt");
                        if (file3.exists()) {
                            if (file3.length() <= 65536) {
                                sg.i iVar2 = ze.f5435a;
                                ArrayList arrayListC2 = ze.c(hg.l.A(file3));
                                if (!arrayListC2.isEmpty()) {
                                    int size = arrayListC2.size();
                                    while (i4 < size) {
                                        Object obj = arrayListC2.get(i4);
                                        i4++;
                                        String str = (String) obj;
                                        if (x8.b.g("-Xm[sxn][0-9]+[mMgG]", "compile(...)", str, "input", str)) {
                                        }
                                    }
                                }
                            }
                            d("Custom JVM arguments require manual review. McHost controls the heap.");
                            throw null;
                        }
                        return new pi("1.12.2", strOptString, 25, "libraries/com/cleanroommc/cleanroom/0.7.12-alpha/unix_args.txt", th.E("-Dfml.queryResult=confirm"), "top.outlands.foundation.boot.Foundation", th.F("--tweakClass", "net.minecraftforge.fml.common.launcher.FMLServerTweaker"), null, listG0, f4706b, "prepared-cleanroom-v1", 3456);
                    }
                }
                d("Unrecognized Cleanroom launch arguments.");
                throw null;
            }
        }
        throw new sc("UNKNOWN_INSTALL_FORMAT", "Unsupported Cleanroom installation record.", uVar);
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-cleanroom-v1";
    }
}
