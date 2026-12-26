package cf;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4663a = wf.l.W(new String[]{"net.minecraftforge.fml.relauncher.ServerLaunchWrapper", "cpw.mods.fml.relauncher.ServerLaunchWrapper"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f4664b = new o0("https://chickenbones.net/maven/codechicken/CodeChickenLib/1.7.10-1.1.3.140/CodeChickenLib-1.7.10-1.1.3.140-universal.jar", "CodeChickenLib-1.7.10-1.1.3.140-universal.jar", 314810, new a("SHA-256", "7967608b79942386d676aa10e36d8e789aea4e8c63e9b75c4bedf84506244e1a", true));

    public static final void a(String str) {
        throw new sc("UNKNOWN_INSTALL_FORMAT", str, wf.u.f35061a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[LOOP:2: B:30:0x0096->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x008e A[EDGE_INSN: B:28:0x008e->B:69:0x010f BREAK  A[LOOP:2: B:30:0x0096->B:108:?]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:34:0x00b7, B:36:0x00bf, B:43:0x00d3, B:45:0x00e5, B:54:0x00f7, B:55:0x00fa, B:44:0x00d7, B:52:0x00f5), top: B:86:0x00b7, outer: #3, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #1 {all -> 0x00f2, blocks: (B:34:0x00b7, B:36:0x00bf, B:43:0x00d3, B:45:0x00e5, B:54:0x00f7, B:55:0x00fa, B:44:0x00d7, B:52:0x00f5), top: B:86:0x00b7, outer: #3, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0121  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Object b(File file, String str, fc fcVar, gc gcVar) {
        int size;
        int i4;
        File file2;
        String name;
        boolean z2;
        boolean z8;
        JarFile jarFile;
        ZipEntry entry;
        long size2;
        InputStream inputStream;
        String str2;
        boolean z10;
        Object objInvoke;
        if (kotlin.jvm.internal.m.a(str, "1.7.10")) {
            File file3 = new File(file, "mods");
            File file4 = new File(file3, str);
            File[] fileArrListFiles = file3.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            List listU = wf.l.U(fileArrListFiles);
            File[] fileArrListFiles2 = file4.listFiles();
            if (fileArrListFiles2 == null) {
                fileArrListFiles2 = new File[0];
            }
            ArrayList arrayListA0 = wf.m.A0(wf.l.U(fileArrListFiles2), listU);
            ArrayList arrayList = new ArrayList();
            int size3 = arrayListA0.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj = arrayListA0.get(i10);
                i10++;
                File file5 = (File) obj;
                if (file5.isFile() && hg.l.v(file5).equalsIgnoreCase("jar")) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    size = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            z10 = true;
                            break;
                        }
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        file2 = (File) obj2;
                        kotlin.jvm.internal.m.c(file2);
                        name = file2.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.Y(name, "CodeChickenCore", true)) {
                            z8 = true;
                        } else {
                            try {
                                jarFile = new JarFile(file2, false);
                                try {
                                    entry = jarFile.getEntry("dependancies.info");
                                    if (entry != null) {
                                        size2 = entry.getSize();
                                        if (1 <= size2 || size2 >= 8193) {
                                            entry = null;
                                        }
                                        if (entry != null) {
                                            inputStream = jarFile.getInputStream(entry);
                                            try {
                                                kotlin.jvm.internal.m.c(inputStream);
                                                str2 = new String(s5.r.n(inputStream), sg.a.f32172a);
                                                inputStream.close();
                                                if (sg.k.e0(str2, "CodeChickenLib", false)) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                            } catch (Throwable th2) {
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    v6.a.e(inputStream, th2);
                                                    throw th3;
                                                }
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                    jarFile.close();
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        v6.a.e(jarFile, th4);
                                        throw th5;
                                    }
                                }
                            } catch (IOException unused) {
                                z2 = false;
                            }
                            if (z2) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        }
                        if (z8) {
                            z10 = false;
                            break;
                        }
                    }
                } else {
                    z10 = true;
                    break;
                }
                if (!z10) {
                    if (!file4.mkdirs() || file4.isDirectory()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    o0 o0Var = f4664b;
                    objInvoke = fcVar.invoke(o0Var, new File(file4, o0Var.f4476b), gcVar);
                    if (objInvoke == bg.a.f2840a) {
                        return objInvoke;
                    }
                }
            } else {
                int size4 = arrayList.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    String name2 = ((File) obj3).getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (sg.r.Y(name2, "CodeChickenLib", true)) {
                    }
                }
                if (arrayList.isEmpty()) {
                    size = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            z10 = true;
                            break;
                        }
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        file2 = (File) obj4;
                        kotlin.jvm.internal.m.c(file2);
                        name = file2.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.Y(name, "CodeChickenCore", true)) {
                            jarFile = new JarFile(file2, false);
                            entry = jarFile.getEntry("dependancies.info");
                            if (entry != null) {
                                size2 = entry.getSize();
                                if (1 <= size2) {
                                    entry = null;
                                } else {
                                    entry = null;
                                }
                                if (entry != null) {
                                    inputStream = jarFile.getInputStream(entry);
                                    kotlin.jvm.internal.m.c(inputStream);
                                    str2 = new String(s5.r.n(inputStream), sg.a.f32172a);
                                    inputStream.close();
                                    if (sg.k.e0(str2, "CodeChickenLib", false)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = false;
                            }
                            jarFile.close();
                            if (z2) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        } else {
                            z8 = true;
                        }
                        if (z8) {
                            z10 = false;
                            break;
                        }
                    }
                } else {
                    z10 = true;
                    break;
                }
                if (!z10) {
                    if (!file4.mkdirs() || file4.isDirectory()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    o0 o0Var2 = f4664b;
                    objInvoke = fcVar.invoke(o0Var2, new File(file4, o0Var2.f4476b), gcVar);
                    if (objInvoke == bg.a.f2840a) {
                        return objInvoke;
                    }
                }
            }
        }
        return vf.r.f34459a;
    }
}
