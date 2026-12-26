package cf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f4484a = th.F(new n3("1.20.1", hj.r("0.16.10"), 17, 16521385, "a5059a249283f686bc49bc4c2606fce7b665102983f396996f47c11245fee21059554db5f9bdf63fa41ec954282a9ee3646ea42997f37bedb0af8b14944704f4", "/mchost-compat/dh-headless-1201.jar", "e6a34c9f437725d141da6ba255615156a2b38c08de2930db186c9317855fd6f0", "dh-config-gui-1201", 0, null), new n3("1.21", wf.l.W(new String[]{"0.16.2", "0.16.5"}), 21, 16434734, "ab859cce51240b7521552b072436e9526bab81998f8a488be416458e0f2bd401faf720f55e0fa88d5c8dd12c0bc01691ee47b95ce259d0f7c9cb06f57aeb1aa8", "/mchost-compat/dh-headless-121.jar", "8cd9d65e1d6156ff2ee89fa1b809fcb608c306392f7e7bcfb770cc74d121fe99", "dh-config-gui-121", 627640, "6c9e7091b7b596b43f3e61e23a7074067864ed310ade9fbba829ad1db6ae8f7fb895df04b4fd69ce1354bb8949fab44c214486e05b54a4956a3c2cb277e9c0cf"));

    public static m3 a(File file, String minecraft, q7 q7Var, String str, int i4) {
        int i10;
        File[] fileArrListFiles;
        boolean z2;
        int i11;
        int i12;
        String str2;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var == q7.f4674c) {
            Iterator it = f4484a.iterator();
            boolean z8 = false;
            Object obj = null;
            while (true) {
                i10 = 1;
                if (!it.hasNext()) {
                    if (!z8) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                n3 n3Var = (n3) next;
                if (n3Var.f4380a.equals(minecraft) && n3Var.f4381b.contains(str)) {
                    if (i4 != n3Var.f4382c) {
                        continue;
                    } else if (!z8) {
                        obj = next;
                        z8 = true;
                    }
                }
                obj = null;
                break;
            }
            n3 n3Var2 = (n3) obj;
            if (n3Var2 != null) {
                String str3 = n3Var2.f4384e;
                String str4 = n3Var2.f4386g;
                String str5 = n3Var2.j;
                if (file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                    File file2 = new File(file, "mods");
                    if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File file3 : fileArrListFiles) {
                            if (a4.a.z(file3, "getName(...)", ".jar", true)) {
                                arrayList.add(file3);
                            }
                        }
                        int size = arrayList.size();
                        if (1 <= size && size < 513) {
                            if (!arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj2 = arrayList.get(i13);
                                    i13++;
                                    File file4 = (File) obj2;
                                    if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                                    }
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int size3 = arrayList.size();
                            int i14 = 0;
                            while (i14 < size3) {
                                Object obj3 = arrayList.get(i14);
                                i14++;
                                File file5 = (File) obj3;
                                String str6 = str5;
                                if (file5.length() == n3Var2.f4383d && a4.a.y(file5, "SHA-512", str3)) {
                                    arrayList2.add(obj3);
                                }
                                str5 = str6;
                            }
                            String str7 = str5;
                            if (arrayList2.size() != 1) {
                                return null;
                            }
                            if (str7 != null) {
                                if (arrayList.isEmpty()) {
                                    i12 = 0;
                                } else {
                                    int size4 = arrayList.size();
                                    i12 = 0;
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj4 = arrayList.get(i15);
                                        i15++;
                                        File file6 = (File) obj4;
                                        if (file6.length() == n3Var2.f4388i) {
                                            str2 = str7;
                                            if (a4.a.y(file6, "SHA-512", str2) && (i12 = i12 + 1) < 0) {
                                                th.M();
                                                throw null;
                                            }
                                        } else {
                                            str2 = str7;
                                        }
                                        str7 = str2;
                                        i10 = 1;
                                    }
                                }
                                if (i12 != i10) {
                                    return null;
                                }
                            }
                            File file7 = new File(file2, "McHostDhHeadless.jar");
                            if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
                                return null;
                            }
                            int iJ0 = wf.a0.j0(wf.n.T(arrayList, 10));
                            if (iJ0 < 16) {
                                iJ0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                            int size5 = arrayList.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj5 = arrayList.get(i16);
                                i16++;
                                File file8 = (File) obj5;
                                linkedHashMap.put(file8.getName(), d.m(file8, "SHA-256", new af.w0(8)));
                            }
                            InputStream resourceAsStream = o3.class.getResourceAsStream(n3Var2.f4385f);
                            if (resourceAsStream == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            try {
                                byte[] bArr = new byte[65537];
                                int i17 = 0;
                                while (i17 < 65537 && (i11 = resourceAsStream.read(bArr, i17, 65537 - i17)) >= 0) {
                                    if (!(i11 > 0)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    i17 += i11;
                                }
                                if (!(1 <= i17 && i17 < 65537)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, i17);
                                kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrCopyOf);
                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new r(14), 30), str4)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                resourceAsStream.close();
                                if (!file7.createNewFile()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(file7);
                                try {
                                    fileOutputStream.write(bArrCopyOf);
                                    fileOutputStream.getFD().sync();
                                    if (!a4.a.A(fileOutputStream, file7, "SHA-256", str4)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    if (linkedHashMap.isEmpty()) {
                                        z2 = true;
                                        break;
                                    }
                                    Iterator it2 = linkedHashMap.entrySet().iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z2 = true;
                                            break;
                                        }
                                        Map.Entry entry = (Map.Entry) it2.next();
                                        if (!a4.a.y(new File(file2, (String) entry.getKey()), "SHA-256", (String) entry.getValue())) {
                                            z2 = false;
                                            break;
                                        }
                                    }
                                    if (!z2) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    File[] fileArrListFiles2 = file2.listFiles();
                                    kotlin.jvm.internal.m.c(fileArrListFiles2);
                                    int i18 = 0;
                                    for (File file9 : fileArrListFiles2) {
                                        if (a4.a.z(file9, "getName(...)", ".jar", true)) {
                                            i18++;
                                        }
                                    }
                                    if (i18 == linkedHashMap.size() + 1) {
                                        return new m3(n3Var2.f4387h, str3, linkedHashMap.size(), str4);
                                    }
                                    throw new IllegalStateException("Check failed.");
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(fileOutputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    v6.a.e(resourceAsStream, th4);
                                    throw th5;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
