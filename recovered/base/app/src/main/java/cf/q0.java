package cf;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f4646a = new q0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4647b = new a("SHA-256", "27568b0b1b9aba88303d4f0af631b8fc4b839d79a7d95cd90aef5dab0d4ecdb8", true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f4648c = new o0("https://github.com/CleanroomMC/Fugue/releases/download/0.25.5/%2BFugue-0.25.5.jar", "+Fugue-0.25.5.jar", 313503, new a("SHA-256", "002bc5dd1e9ba954e8eb6bd14a85a6dc32525ae90c2613aa577c67067c820af3", true));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o0 f4649d = new o0("https://cdn.modrinth.com/data/1mPcAmuy/versions/8faHEzO3/Forgelin-Continuous-2.4.20.0.jar", "Forgelin-Continuous-2.4.20.0.jar", 8020330, new a("SHA-256", "9898d49661eb8f52e8b8ec0d4d8e8fd6ab09c3a068be9425b55260215406794d", true));

    public static boolean a(q7 loader, String minecraft, String str) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loader, "loader");
        if (loader == q7.f4673b && minecraft.equals("1.12.2")) {
            return str == null || b(str);
        }
        return false;
    }

    public static boolean b(String version) {
        kotlin.jvm.internal.m.f(version, "version");
        Pattern patternCompile = Pattern.compile("14\\.23\\.5\\.[0-9]{1,5}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        return patternCompile.matcher(version).matches();
    }

    public static void c(File file, File file2) throws IOException {
        if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IllegalStateException("Check failed.");
        }
        File file3 = new File(file2, file.getName());
        if (!file3.exists()) {
            Files.move(file.toPath(), file3.toPath(), new CopyOption[0]);
        } else {
            throw new IllegalStateException(("Duplicate mod file " + file.getName()).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x021c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0223  */
    /* JADX WARN: Code duplicated, block: B:133:0x0241  */
    /* JADX WARN: Code duplicated, block: B:136:0x025f  */
    /* JADX WARN: Code duplicated, block: B:156:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[LOOP:0: B:127:0x0221->B:158:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169  */
    public final Object d(File file, String str, fc fcVar, cg.c cVar) throws IOException {
        p0 p0Var;
        File file2;
        ArrayList arrayList;
        File file3;
        String str2;
        boolean z2;
        ArrayList arrayList2;
        boolean z8;
        boolean z10;
        boolean zR;
        Attributes mainAttributes;
        String value;
        int size;
        int i4;
        boolean z11;
        String name;
        File file4;
        o0 o0Var;
        String str3;
        File file5;
        fc fcVar2 = fcVar;
        if (cVar instanceof p0) {
            p0Var = (p0) cVar;
            int i10 = p0Var.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                p0Var.D = i10 - Integer.MIN_VALUE;
            } else {
                p0Var = new p0(this, cVar);
            }
        } else {
            p0Var = new p0(this, cVar);
        }
        Object obj = p0Var.f4547f;
        bg.a aVar = bg.a.f2840a;
        int i11 = p0Var.D;
        if (i11 != 0) {
            if (i11 == 1) {
                arrayList2 = p0Var.f4546e;
                File file6 = p0Var.f4545d;
                fc fcVar3 = p0Var.f4544c;
                str2 = p0Var.f4543b;
                file3 = p0Var.f4542a;
                n5.y(obj);
                file2 = file6;
                fcVar2 = fcVar3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = p0Var.f4543b;
                file5 = p0Var.f4542a;
                n5.y(obj);
            }
            str2 = str3;
            file3 = file5;
            File file7 = new File(file3, ".mchost-cleanroom.json");
            String string = s.f0.t("cleanroom", "0.7.12-alpha", "minecraft", "1.12.2").put("forge", str2).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            hg.l.H(file7, string);
            return vf.r.f34459a;
        }
        n5.y(obj);
        if (!b(str)) {
            throw new IllegalArgumentException("Unsupported Forge 1.12.2 build.");
        }
        file2 = new File(file, "mods");
        if (!file2.isDirectory()) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "The server pack has no mods folder.", wf.u.f35061a);
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file8 : fileArrListFiles) {
            if (file8.isFile() && hg.l.v(file8).equalsIgnoreCase("jar")) {
                arrayList3.add(file8);
            }
        }
        List listH0 = wf.m.H0(arrayList3, new b(2));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listH0) {
            File file9 = (File) obj2;
            kotlin.jvm.internal.m.c(file9);
            try {
                JarFile jarFile = new JarFile(file9, false);
                try {
                    Manifest manifest = jarFile.getManifest();
                    zR = sg.r.R((manifest == null || (mainAttributes = manifest.getMainAttributes()) == null || (value = mainAttributes.getValue("ModSide")) == null) ? null : sg.k.V0(value).toString(), "CLIENT");
                    jarFile.close();
                    if (zR) {
                        arrayList4.add(obj2);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(jarFile, th2);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
                zR = false;
            }
        }
        int size2 = arrayList4.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj3 = arrayList4.get(i12);
            i12++;
            File file10 = (File) obj3;
            kotlin.jvm.internal.m.c(file10);
            c(file10, new File(file, "mods-client-only"));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : listH0) {
            File file11 = (File) obj4;
            if (file11.exists()) {
                try {
                    JarFile jarFile2 = new JarFile(file11, false);
                    try {
                        boolean z12 = jarFile2.getEntry("net/shadowfacts/forgelin/Forgelin.class") != null;
                        jarFile2.close();
                        if (z12) {
                            String name2 = file11.getName();
                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                            if (sg.r.Y(name2, "Forgelin-Continuous", true)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                        } else {
                            z8 = false;
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            v6.a.e(jarFile2, th4);
                            throw th5;
                        }
                    }
                } catch (IOException unused2) {
                }
                if (z8) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList5.add(obj4);
            }
        }
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj5 = arrayList5.get(i13);
            i13++;
            File file12 = (File) obj5;
            kotlin.jvm.internal.m.c(file12);
            c(file12, new File(file, "mods-replaced"));
        }
        File[] fileArrListFiles2 = file2.listFiles();
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        arrayList = new ArrayList();
        for (File file13 : fileArrListFiles2) {
            if (file13.isFile() && hg.l.v(file13).equalsIgnoreCase("jar")) {
                arrayList.add(file13);
            }
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList.isEmpty()) {
                z2 = true;
                break;
            }
            int size4 = arrayList.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size4) {
                    z2 = true;
                    break;
                }
                Object obj6 = arrayList.get(i14);
                i14++;
                String name3 = ((File) obj6).getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                if (sg.r.Y(name3, "Forgelin-Continuous", true)) {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                o0 o0Var2 = f4649d;
                File file14 = new File(file2, o0Var2.f4476b);
                p0Var.f4542a = file;
                p0Var.f4543b = str;
                p0Var.f4544c = fcVar2;
                p0Var.f4545d = file2;
                p0Var.f4546e = arrayList;
                p0Var.D = 1;
                if (fcVar2.invoke(o0Var2, file14, p0Var) != aVar) {
                    file3 = file;
                    arrayList2 = arrayList;
                    str2 = str;
                }
            }
            return aVar;
        }
        file3 = file;
        str2 = str;
        if (arrayList != null || !arrayList.isEmpty()) {
            size = arrayList.size();
            i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z11 = true;
                    break;
                }
                Object obj7 = arrayList.get(i4);
                i4++;
                name = ((File) obj7).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.k.e0(name, "fugue", true)) {
                    z11 = false;
                    break;
                }
            }
        } else {
            z11 = true;
        }
        if (z11) {
            o0Var = f4648c;
            file4 = new File(file2, o0Var.f4476b);
            p0Var.f4542a = file3;
            p0Var.f4543b = str2;
            p0Var.f4544c = null;
            p0Var.f4545d = null;
            p0Var.f4546e = null;
            p0Var.D = 2;
            if (fcVar2.invoke(o0Var, file4, p0Var) != aVar) {
                str3 = str2;
                file5 = file3;
                str2 = str3;
                file3 = file5;
            }
            return aVar;
        }
        File file15 = new File(file3, ".mchost-cleanroom.json");
        String string2 = s.f0.t("cleanroom", "0.7.12-alpha", "minecraft", "1.12.2").put("forge", str2).toString();
        kotlin.jvm.internal.m.e(string2, "toString(...)");
        hg.l.H(file15, string2);
        return vf.r.f34459a;
        arrayList = arrayList2;
        if (arrayList != null) {
            size = arrayList.size();
            i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z11 = true;
                    break;
                }
                Object obj8 = arrayList.get(i4);
                i4++;
                name = ((File) obj8).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.k.e0(name, "fugue", true)) {
                    z11 = false;
                    break;
                }
            }
        } else {
            size = arrayList.size();
            i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z11 = true;
                    break;
                }
                Object obj9 = arrayList.get(i4);
                i4++;
                name = ((File) obj9).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.k.e0(name, "fugue", true)) {
                    z11 = false;
                    break;
                }
            }
        }
        if (z11) {
            o0Var = f4648c;
            file4 = new File(file2, o0Var.f4476b);
            p0Var.f4542a = file3;
            p0Var.f4543b = str2;
            p0Var.f4544c = null;
            p0Var.f4545d = null;
            p0Var.f4546e = null;
            p0Var.D = 2;
            if (fcVar2.invoke(o0Var, file4, p0Var) != aVar) {
                str3 = str2;
                file5 = file3;
                str2 = str3;
                file3 = file5;
            }
            return aVar;
        }
        File file16 = new File(file3, ".mchost-cleanroom.json");
        String string3 = s.f0.t("cleanroom", "0.7.12-alpha", "minecraft", "1.12.2").put("forge", str2).toString();
        kotlin.jvm.internal.m.e(string3, "toString(...)");
        hg.l.H(file16, string3);
        return vf.r.f34459a;
    }
}
