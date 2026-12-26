package cf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ig f3992a = new ig();

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(5), 30);
    }

    public static byte[] c(String str, int i4, String str2) throws IOException {
        int i10;
        InputStream resourceAsStream = ig.class.getResourceAsStream("/mchost-compat/".concat(str));
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int i11 = i4 + 1;
        try {
            byte[] bArr = new byte[i11];
            int i12 = 0;
            while (i12 < i11 && (i10 = resourceAsStream.read(bArr, i12, i11 - i12)) >= 0) {
                if (i10 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i12 += i10;
            }
            if (i12 != i4) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i12);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            resourceAsStream.close();
            if (kotlin.jvm.internal.m.a(b(bArrCopyOf), str2)) {
                return bArrCopyOf;
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(resourceAsStream, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[LOOP:3: B:79:0x0187->B:126:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Code duplicated, block: B:71:0x013a A[LOOP:2: B:70:0x0138->B:71:0x013a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x017d A[EDGE_INSN: B:77:0x017d->B:86:0x01b6 BREAK  A[LOOP:3: B:79:0x0187->B:126:?]] */
    /* JADX WARN: Code duplicated, block: B:78:0x017f A[Catch: all -> 0x01b3, TryCatch #1 {all -> 0x01b3, blocks: (B:73:0x0163, B:75:0x0172, B:88:0x01ba, B:90:0x0210, B:96:0x0226, B:97:0x022b, B:98:0x022c, B:99:0x0231, B:78:0x017f, B:79:0x0187, B:81:0x018d, B:104:0x0236, B:105:0x0239, B:74:0x0168, B:102:0x0234), top: B:112:0x0163, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x018d A[Catch: all -> 0x01b3, TRY_LEAVE, TryCatch #1 {all -> 0x01b3, blocks: (B:73:0x0163, B:75:0x0172, B:88:0x01ba, B:90:0x0210, B:96:0x0226, B:97:0x022b, B:98:0x022c, B:99:0x0231, B:78:0x017f, B:79:0x0187, B:81:0x018d, B:104:0x0236, B:105:0x0239, B:74:0x0168, B:102:0x0234), top: B:112:0x0163, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ba A[Catch: all -> 0x01b3, TRY_ENTER, TryCatch #1 {all -> 0x01b3, blocks: (B:73:0x0163, B:75:0x0172, B:88:0x01ba, B:90:0x0210, B:96:0x0226, B:97:0x022b, B:98:0x022c, B:99:0x0231, B:78:0x017f, B:79:0x0187, B:81:0x018d, B:104:0x0236, B:105:0x0239, B:74:0x0168, B:102:0x0234), top: B:112:0x0163, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0222  */
    /* JADX WARN: Code duplicated, block: B:96:0x0226 A[Catch: all -> 0x01b3, TRY_ENTER, TryCatch #1 {all -> 0x01b3, blocks: (B:73:0x0163, B:75:0x0172, B:88:0x01ba, B:90:0x0210, B:96:0x0226, B:97:0x022b, B:98:0x022c, B:99:0x0231, B:78:0x017f, B:79:0x0187, B:81:0x018d, B:104:0x0236, B:105:0x0239, B:74:0x0168, B:102:0x0234), top: B:112:0x0163, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x022c A[Catch: all -> 0x01b3, TryCatch #1 {all -> 0x01b3, blocks: (B:73:0x0163, B:75:0x0172, B:88:0x01ba, B:90:0x0210, B:96:0x0226, B:97:0x022b, B:98:0x022c, B:99:0x0231, B:78:0x017f, B:79:0x0187, B:81:0x018d, B:104:0x0236, B:105:0x0239, B:74:0x0168, B:102:0x0234), top: B:112:0x0163, inners: #0, #2 }] */
    public final List a(File file, String mc2, q7 q7Var, String version, int i4) {
        File[] fileArrListFiles;
        int size;
        int i10;
        int i11;
        File file2;
        File file3;
        LinkedHashMap linkedHashMap;
        int iJ0;
        int size2;
        int i12;
        File file4;
        FileOutputStream fileOutputStream;
        Iterator it;
        File file5;
        String str;
        boolean z2;
        List listF;
        kotlin.jvm.internal.m.f(mc2, "mc");
        kotlin.jvm.internal.m.f(version, "version");
        if (mc2.equals("1.21.11") && q7Var == q7.f4674c && version.equals("0.19.2") && i4 == 21) {
            File file6 = new File(file, "mods");
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file6.isDirectory() && !Files.isSymbolicLink(file6.toPath()) && kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file6.listFiles()) != null) {
                ArrayList arrayList = new ArrayList();
                boolean z8 = false;
                for (File file7 : fileArrListFiles) {
                    if (a4.a.w(file7, file7, "jar")) {
                        arrayList.add(file7);
                    }
                }
                int size3 = arrayList.size();
                if (1 <= size3 && size3 < 513) {
                    if (arrayList.isEmpty()) {
                        if (arrayList.isEmpty()) {
                            i10 = 0;
                        } else {
                            size = arrayList.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                file2 = (File) obj;
                                if (file2.length() != 22113 && a4.a.y(file2, "SHA-256", "7cc0cd8d7063fb444c8453b7377d77a2fcd8d4d5bc7183d17fe862bdeabe4e3d") && (i10 = i10 + 1) < 0) {
                                    th.M();
                                    throw null;
                                }
                            }
                        }
                        if (i10 == 1) {
                            file3 = new File(file6, "McHostReviewedDatapackValidator.jar");
                            if (!file3.exists() && !Files.isSymbolicLink(file3.toPath())) {
                                iJ0 = wf.a0.j0(wf.n.T(arrayList, 10));
                                if (iJ0 < 16) {
                                    iJ0 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iJ0);
                                size2 = arrayList.size();
                                i12 = 0;
                                while (i12 < size2) {
                                    Object obj2 = arrayList.get(i12);
                                    i12++;
                                    File file8 = (File) obj2;
                                    a4.a.p(file8, file8, "SHA-256", linkedHashMap, obj2);
                                }
                                byte[] bArrC = c("reviewed-datapack-validator-12111.jar", 2312, "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f");
                                file4 = Files.createTempFile(file6.toPath(), "mchost-datapack-validator-", ".part", new FileAttribute[0]).toFile();
                                try {
                                    fileOutputStream = new FileOutputStream(file4);
                                    try {
                                        fileOutputStream.write(bArrC);
                                        fileOutputStream.getFD().sync();
                                        fileOutputStream.close();
                                        if (linkedHashMap.isEmpty()) {
                                            z2 = true;
                                            break;
                                        }
                                        it = linkedHashMap.entrySet().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                z2 = true;
                                                break;
                                            }
                                            Map.Entry entry = (Map.Entry) it.next();
                                            file5 = (File) entry.getKey();
                                            str = (String) entry.getValue();
                                            kotlin.jvm.internal.m.c(file5);
                                            if (!kotlin.jvm.internal.m.a(d.m(file5, "SHA-256", new af.w0(8)), str)) {
                                                z2 = false;
                                                break;
                                            }
                                        }
                                        if (z2) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        Files.move(file4.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
                                        listF = f0.f(file, th.E(new yf("reviewed-datapack-server-validator-27b4", 22113L, "7cc0cd8d7063fb444c8453b7377d77a2fcd8d4d5bc7183d17fe862bdeabe4e3d", th.E(new xf("com/bizcub/simpleDatapacks/mixin/PackRepositoryMixin.class", "881ba3abba49bbfc68c4f15b300d8109d88bdb852312b67cc33515b979d20a9c", "595628f5f3d4de70dd5eaa9b5ecbaa476d130c3b8dc6593747cfe8381f0c447d", 3869, new androidx.room.h(1, this, ig.class, "patch", "patch([B)[B", 0, 13))), 0, 192)));
                                        if (listF.size() == 1 && kotlin.jvm.internal.m.a(d.m(file3, "SHA-256", new af.w0(8)), "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f")) {
                                            z8 = true;
                                        }
                                        if (z8) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        file4.delete();
                                        return listF;
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            v6.a.e(fileOutputStream, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    file4.delete();
                                    throw th4;
                                }
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj3 = arrayList.get(i13);
                            i13++;
                            File file9 = (File) obj3;
                            if (!file9.isFile() || Files.isSymbolicLink(file9.toPath()) || !kotlin.jvm.internal.m.a(file9.getCanonicalFile().getParentFile(), file6.getCanonicalFile())) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            i10 = 0;
                        } else {
                            size = arrayList.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                                Object obj4 = arrayList.get(i11);
                                i11++;
                                file2 = (File) obj4;
                                if (file2.length() != 22113) {
                                }
                            }
                        }
                        if (i10 == 1) {
                            file3 = new File(file6, "McHostReviewedDatapackValidator.jar");
                            if (!file3.exists()) {
                                iJ0 = wf.a0.j0(wf.n.T(arrayList, 10));
                                if (iJ0 < 16) {
                                    iJ0 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iJ0);
                                size2 = arrayList.size();
                                i12 = 0;
                                while (i12 < size2) {
                                    Object obj5 = arrayList.get(i12);
                                    i12++;
                                    File file10 = (File) obj5;
                                    a4.a.p(file10, file10, "SHA-256", linkedHashMap, obj5);
                                }
                                byte[] bArrC2 = c("reviewed-datapack-validator-12111.jar", 2312, "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f");
                                file4 = Files.createTempFile(file6.toPath(), "mchost-datapack-validator-", ".part", new FileAttribute[0]).toFile();
                                fileOutputStream = new FileOutputStream(file4);
                                fileOutputStream.write(bArrC2);
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                if (linkedHashMap.isEmpty()) {
                                    z2 = true;
                                    break;
                                }
                                it = linkedHashMap.entrySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z2 = true;
                                        break;
                                    }
                                    Map.Entry entry2 = (Map.Entry) it.next();
                                    file5 = (File) entry2.getKey();
                                    str = (String) entry2.getValue();
                                    kotlin.jvm.internal.m.c(file5);
                                    if (!kotlin.jvm.internal.m.a(d.m(file5, "SHA-256", new af.w0(8)), str)) {
                                        z2 = false;
                                        break;
                                    }
                                }
                                if (z2) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Files.move(file4.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
                                listF = f0.f(file, th.E(new yf("reviewed-datapack-server-validator-27b4", 22113L, "7cc0cd8d7063fb444c8453b7377d77a2fcd8d4d5bc7183d17fe862bdeabe4e3d", th.E(new xf("com/bizcub/simpleDatapacks/mixin/PackRepositoryMixin.class", "881ba3abba49bbfc68c4f15b300d8109d88bdb852312b67cc33515b979d20a9c", "595628f5f3d4de70dd5eaa9b5ecbaa476d130c3b8dc6593747cfe8381f0c447d", 3869, new androidx.room.h(1, this, ig.class, "patch", "patch([B)[B", 0, 13))), 0, 192)));
                                if (listF.size() == 1) {
                                    z8 = true;
                                }
                                if (z8) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                file4.delete();
                                return listF;
                            }
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }
}
