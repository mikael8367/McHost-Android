package cf;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.jar.JarFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ue implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ue f5021a = new ue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f5022b = q7.f4673b;

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Forge installation changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f5022b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cf.r7
    public final pi c(File root) throws IOException {
        String name;
        int i4;
        int i10;
        int i11;
        Object obj;
        String str;
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = new File(root, "libraries/net/minecraftforge/forge").listFiles();
        int i12 = 0;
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
        wf.u uVar = wf.u.f35061a;
        if (file2 == null || (name = file2.getName()) == null) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "One Forge installation is required.", uVar);
        }
        String strP0 = sg.k.P0(name, '-');
        String strK0 = sg.k.K0('-', name, name);
        if (!o5.e(strP0, strK0)) {
            throw new IllegalArgumentException("Unsupported Forge SecureModules generation.");
        }
        String strO = s.f0.o("libraries/net/minecraftforge/forge/", name, "/unix_args.txt");
        File file3 = new File(root, strO);
        if (file3.isFile()) {
            long length = file3.length();
            if (1 <= length && length < 65537 && file3.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                sg.i iVar = ze.f5435a;
                ArrayList arrayListC = ze.c(hg.l.A(file3));
                int iIndexOf = arrayListC.indexOf("net.minecraftforge.bootstrap.BootstrapLauncher");
                if (iIndexOf <= 0 || arrayListC.lastIndexOf("net.minecraftforge.bootstrap.BootstrapLauncher") != iIndexOf) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                List listI0 = wf.m.I0(arrayListC, iIndexOf);
                ze.f(root, listI0);
                Iterator it = listI0.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = i12;
                        i10 = iIndexOf;
                        i13 = -1;
                        break;
                    }
                    i4 = i12;
                    String str2 = (String) it.next();
                    i10 = iIndexOf;
                    if (kotlin.jvm.internal.m.a(str2, "-p") || kotlin.jvm.internal.m.a(str2, "--module-path")) {
                        break;
                    }
                    i13++;
                    iIndexOf = i10;
                    i12 = i4;
                }
                int i14 = 1;
                CharSequence charSequence = (CharSequence) listI0.get(i13 + 1);
                char[] cArr = new char[1];
                cArr[i4] = ':';
                Iterator it2 = sg.k.G0(charSequence, cArr, 6).iterator();
                int i15 = i4;
                Object obj2 = null;
                while (true) {
                    if (!it2.hasNext()) {
                        i11 = i14;
                        if (i15 != 0) {
                            obj = obj2;
                            break;
                        }
                        break;
                    }
                    Object next = it2.next();
                    i11 = i14;
                    Iterator it3 = it2;
                    if (!sg.r.Y((String) next, "libraries/net/minecraftforge/bootstrap/", i4)) {
                        i14 = i11;
                    } else if (i15 == 0) {
                        obj2 = next;
                        i14 = i11;
                        i15 = i14;
                    }
                    it2 = it3;
                    i4 = 0;
                    obj = null;
                    break;
                }
                String str3 = (String) obj;
                if (str3 == null) {
                    throw new sc("UNKNOWN_INSTALL_FORMAT", "Forge bootstrap library missing or ambiguous.", uVar);
                }
                JarFile jarFile = new JarFile(new File(root, str3), false);
                try {
                    if (jarFile.getEntry("net/minecraftforge/bootstrap/BootstrapLauncher.class") == null) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    jarFile.close();
                    List listG0 = wf.m.g0(i10 + 1, arrayListC);
                    if (listG0.size() != 10) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    ArrayList arrayListT0 = wf.m.T0(listG0, 2, 2);
                    int iJ0 = wf.a0.j0(wf.n.T(arrayListT0, 10));
                    if (iJ0 < 16) {
                        iJ0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                    int size = arrayListT0.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayListT0.get(i16);
                        i16++;
                        List list = (List) obj3;
                        linkedHashMap.put(list.get(0), list.get(i11));
                        listG0 = listG0;
                        i11 = 1;
                    }
                    List list2 = listG0;
                    if (linkedHashMap.size() != 5 || !kotlin.jvm.internal.m.a(linkedHashMap.get("--launchTarget"), "forge_server") || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.mcVersion"), strP0) || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.forgeVersion"), strK0) || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.forgeGroup"), "net.minecraftforge") || (str = (String) linkedHashMap.get("--fml.mcpVersion")) == null || !x8.b.f("[0-9.]+", "compile(...)", str)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    sg.i iVar2 = ze.f5435a;
                    ze.e(root, l.c.j("libraries/net/minecraftforge/forge/", name, "/forge-", name, "-universal.jar"));
                    ze.e(root, "libraries/net/minecraftforge/forge/" + name + "/forge-" + name + "-server.jar");
                    File file4 = new File(root, "user_jvm_args.txt");
                    if (file4.exists()) {
                        if (file4.length() <= 65536) {
                            ArrayList arrayListC2 = ze.c(hg.l.A(file4));
                            if (!arrayListC2.isEmpty()) {
                                int size2 = arrayListC2.size();
                                int i17 = 0;
                                while (i17 < size2) {
                                    Object obj4 = arrayListC2.get(i17);
                                    i17++;
                                    String str4 = (String) obj4;
                                    if (x8.b.g("-Xm[sx][0-9]+[mMgG]", "compile(...)", str4, "input", str4)) {
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    return new pi(strP0, strK0, 17, strO, listI0, "net.minecraftforge.bootstrap.BootstrapLauncher", list2, null, null, f5022b, "prepared-forge-secure-bootstrap-v1", 3968);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(jarFile, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-forge-secure-bootstrap-v1";
    }
}
