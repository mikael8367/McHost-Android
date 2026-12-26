package cf;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b5 implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f3281a = new b5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f3282b = q7.f4673b;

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
        return f3282b;
    }

    @Override // cf.r7
    public final pi c(File root) {
        String name;
        int i4;
        String str;
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = new File(root, "libraries/net/minecraftforge/forge").listFiles();
        int i10 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                arrayList.add(file);
            }
        }
        File file2 = (File) wf.m.F0(arrayList);
        if (file2 == null || (name = file2.getName()) == null) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "One Forge installation is required.", wf.u.f35061a);
        }
        String strP0 = sg.k.P0(name, '-');
        Object obj = o5.f4487a;
        if (!o5.b(strP0, sg.k.K0('-', name, name))) {
            throw new IllegalArgumentException("Unsupported Forge generation.");
        }
        String strO = s.f0.o("libraries/net/minecraftforge/forge/", name, "/unix_args.txt");
        File file3 = new File(root, strO);
        if (file3.isFile()) {
            long j = 65536;
            if (file3.length() <= 65536) {
                sg.i iVar = ze.f5435a;
                ArrayList arrayListC = ze.c(hg.l.A(file3));
                int iIndexOf = arrayListC.indexOf("cpw.mods.bootstraplauncher.BootstrapLauncher");
                if (iIndexOf <= 0 || arrayListC.lastIndexOf("cpw.mods.bootstraplauncher.BootstrapLauncher") != iIndexOf) {
                    throw new IllegalArgumentException("Forge launch arguments do not name one bootstrap launcher.");
                }
                List listI0 = wf.m.I0(arrayListC, iIndexOf);
                ze.f(root, listI0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listI0) {
                    long j10 = j;
                    if (sg.r.Y((String) obj2, "-DlegacyClassPath=", false)) {
                        arrayList2.add(obj2);
                    }
                    j = j10;
                }
                long j11 = j;
                int i11 = 1;
                if (arrayList2.isEmpty()) {
                    i4 = i11;
                    break;
                }
                int size = arrayList2.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        i4 = i11;
                        break;
                    }
                    Object obj3 = arrayList2.get(i12);
                    i12++;
                    String str2 = (String) obj3;
                    String strK0 = sg.k.K0('=', str2, str2);
                    char[] cArr = new char[i11];
                    cArr[0] = ':';
                    i4 = i11;
                    if (sg.k.G0(strK0, cArr, 6).contains("libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar")) {
                        d.H0(sj.t(root, "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar"));
                        break;
                    }
                    i11 = i4;
                }
                List listG0 = wf.m.g0(iIndexOf + 1, arrayListC);
                if (listG0.size() != 10) {
                    throw new IllegalArgumentException(("Forge launch arguments have " + listG0.size() + " program arguments, expected 10.").toString());
                }
                ArrayList arrayListT0 = wf.m.T0(listG0, 2, 2);
                int iJ0 = wf.a0.j0(wf.n.T(arrayListT0, 10));
                if (iJ0 < 16) {
                    iJ0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                int size2 = arrayListT0.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj4 = arrayListT0.get(i13);
                    i13++;
                    List list = (List) obj4;
                    linkedHashMap.put(list.get(0), list.get(i4));
                    i4 = 1;
                }
                if (linkedHashMap.size() != 5 || !kotlin.jvm.internal.m.a(linkedHashMap.get("--launchTarget"), "forgeserver") || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.mcVersion"), strP0) || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.forgeVersion"), sg.k.K0('-', name, name)) || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.forgeGroup"), "net.minecraftforge") || (str = (String) linkedHashMap.get("--fml.mcpVersion")) == null || !x8.b.f("[0-9.]+", "compile(...)", str)) {
                    throw new IllegalArgumentException(a4.a.f('.', "Forge launch arguments do not match Forge ", name).toString());
                }
                sg.i iVar2 = ze.f5435a;
                ze.e(root, l.c.j("libraries/net/minecraftforge/forge/", name, "/forge-", name, "-universal.jar"));
                ze.e(root, "libraries/net/minecraftforge/forge/" + name + "/forge-" + name + "-server.jar");
                File file4 = new File(root, "user_jvm_args.txt");
                if (file4.exists()) {
                    if (file4.length() <= j11) {
                        ArrayList arrayListC2 = ze.c(hg.l.A(file4));
                        if (!arrayListC2.isEmpty()) {
                            int size3 = arrayListC2.size();
                            while (i10 < size3) {
                                Object obj5 = arrayListC2.get(i10);
                                i10++;
                                String str3 = (String) obj5;
                                if (x8.b.g("-Xm[sxn][0-9]+[mMgG]", "compile(...)", str3, "input", str3)) {
                                }
                            }
                        }
                    }
                    throw new IllegalArgumentException("Custom JVM options in user_jvm_args.txt require review. Only Xms/Xmx are replaced by McHost's RAM setting.");
                }
                return new pi(strP0, sg.k.K0('-', name, name), 17, strO, listI0, "cpw.mods.bootstraplauncher.BootstrapLauncher", listG0, null, null, f3282b, "prepared-forge47-v1", 3968);
            }
        }
        throw new IllegalArgumentException(s.f0.o("Forge launch arguments (", strO, ") are missing or too large.").toString());
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-forge47-v1";
    }
}
