package cf;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4795a = new sg.i("[#;\\s]mchost-secure-profile=(true|false)\\s*$");

    public static String a(File serverDir) {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        File file = new File(serverDir, "server.properties");
        String str = null;
        try {
            if (file.length() > 1048576) {
                objI = null;
            } else {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), sg.a.f32174c), 8192);
                try {
                    rg.g gVar = new rg.g(new rg.b(rg.l.J(androidx.room.p0.j(bufferedReader), 4), new r(0)));
                    do {
                        if (!gVar.hasNext()) {
                            objI = null;
                            break;
                        }
                        sg.g gVarB = f4795a.b((String) gVar.next());
                        objI = gVarB != null ? (String) ((sg.f) gVarB.a()).get(1) : null;
                    } while (objI == null);
                    bufferedReader.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str2 = (String) objI;
        if (str2 != null) {
            return str2;
        }
        try {
            objI2 = sg.k.V0(hg.l.A(new File(serverDir, ".mchost-secure-profile"))).toString();
        } catch (Throwable th5) {
            objI2 = n5.i(th5);
        }
        if (objI2 instanceof vf.h) {
            objI2 = null;
        }
        String str3 = (String) objI2;
        if (str3 != null && (str3.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE) || str3.equals("false"))) {
            str = str3;
        }
        return str;
    }

    public static void b(File serverDir, String str) throws IOException {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        File file = new File(serverDir, ".mchost-secure-profile");
        File file2 = new File(serverDir, ".mchost-secure-profile.tmp");
        hg.l.H(file2, str);
        Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }
}
