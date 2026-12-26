package cf;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bc implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bc f3303a = new bc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f3304b = q7.f4672a;

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f3304b;
    }

    @Override // cf.r7
    public final pi c(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = new File(root, "libraries/net/neoforged/neoforge").listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                arrayList.add(file);
            }
        }
        if (arrayList.size() != 1) {
            throw new IllegalArgumentException("One exact NeoForge installation is required.");
        }
        String name = ((File) wf.m.E0(arrayList)).getName();
        if (!kotlin.jvm.internal.m.a(name, "21.4.156")) {
            throw new IllegalArgumentException("Only the runtime-proven exact FML6 loader is enabled.");
        }
        String strO = s.f0.o("libraries/net/neoforged/neoforge/", name, "/unix_args.txt");
        File file2 = new File(root, strO);
        if (file2.isFile()) {
            long length = file2.length();
            if (1 <= length && length < 65537) {
                sg.i iVar = ze.f5435a;
                ArrayList arrayListC = ze.c(hg.l.A(file2));
                int iIndexOf = arrayListC.indexOf("cpw.mods.bootstraplauncher.BootstrapLauncher");
                if (iIndexOf <= 0 || arrayListC.lastIndexOf("cpw.mods.bootstraplauncher.BootstrapLauncher") != iIndexOf) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                List listI0 = wf.m.I0(arrayListC, iIndexOf);
                ze.f(root, listI0);
                List listG0 = wf.m.g0(iIndexOf + 1, arrayListC);
                if (listG0.size() != 10) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayListT0 = wf.m.T0(listG0, 2, 2);
                int size = arrayListT0.size();
                int i4 = 0;
                while (true) {
                    String str = strO;
                    List list = listI0;
                    if (i4 >= size) {
                        if (!kotlin.jvm.internal.m.a(linkedHashMap.get("--launchTarget"), "neoforgeserver") || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.mcVersion"), "1.21.4") || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.neoForgeVersion"), name)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (!kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.fmlVersion"), "6.0.18")) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (!kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.neoFormVersion"), "20241203.161809")) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        Iterator it = th.F(l.c.j("libraries/net/neoforged/neoforge/", name, "/neoforge-", name, "-universal.jar"), l.c.j("libraries/net/neoforged/neoforge/", name, "/neoforge-", name, "-server.jar"), "libraries/net/minecraft/server/1.21.4/server-1.21.4.jar").iterator();
                        while (it.hasNext()) {
                            ze.e(root, (String) it.next());
                        }
                        File file3 = new File(root, "user_jvm_args.txt");
                        if (file3.exists()) {
                            if (file3.isFile() && file3.length() <= 65536) {
                                sg.i iVar2 = ze.f5435a;
                                ArrayList arrayListC2 = ze.c(hg.l.A(file3));
                                if (!arrayListC2.isEmpty()) {
                                    int size2 = arrayListC2.size();
                                    int i10 = 0;
                                    while (i10 < size2) {
                                        Object obj = arrayListC2.get(i10);
                                        i10++;
                                        String str2 = (String) obj;
                                        if (x8.b.g("-Xm[sx][0-9]+[mMgG]", "compile(...)", str2, "input", str2)) {
                                        }
                                    }
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        return new pi("1.21.4", name, 21, str, list, "cpw.mods.bootstraplauncher.BootstrapLauncher", listG0, null, null, f3304b, "prepared-neoforge-fml6-v1", 3968);
                    }
                    Object obj2 = arrayListT0.get(i4);
                    i4++;
                    ArrayList arrayList2 = arrayListT0;
                    List list2 = (List) obj2;
                    if (!wf.l.W(new String[]{"--launchTarget", "--fml.neoForgeVersion", "--fml.fmlVersion", "--fml.mcVersion", "--fml.neoFormVersion"}).contains(list2.get(0))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (linkedHashMap.put(list2.get(0), list2.get(1)) != null) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    CharSequence input = (CharSequence) list2.get(1);
                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9._-]{1,80}");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    kotlin.jvm.internal.m.f(input, "input");
                    if (!patternCompile.matcher(input).matches()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    strO = str;
                    listI0 = list;
                    arrayListT0 = arrayList2;
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-neoforge-fml6-v1";
    }
}
