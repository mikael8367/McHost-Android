package cf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3315a = wf.z.p0(new vf.g("io/gitlab/jfronny/libjf/mainhttp/impl/MainHttp.class", new vf.g("a5663b583c1059eba8219bf3fb2c154012567775de207539b2e6113428673202", "b88c15ae38a4e46583dfe753f817ce20a224c46b3d8b4362ae10b97e61b85c14")), new vf.g("io/gitlab/jfronny/libjf/mainhttp/impl/mixin/JfMainHTTPMixinPlugin.class", new vf.g("3df503a07f9d17da06e32236bc467133a3cb9cbd6b658f9cee53b62d95fb4748", "3b6c0a77424c8b8d71572708711c0dc2f6bbb9bd7ace9492197323fe31c0a36f")), new vf.g("io/gitlab/jfronny/libjf/mainhttp/api/v0/ServerState.class", new vf.g("d26c2af1cd3f13703c11b2dc793661be50c81d1ac145dba506b342a60e975bdc", "7d863f00099fe87a7a0685c662f893845ae35c114b1f174671bc54b860d88aaa")));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3316b = wf.z.p0(new vf.g("mchost/compat/ReviewedMainHttpHandlers.class", "705c3a9740d26c1157ae4d41ca936982c2be3d0b3bb7daae7fb2e7e4f1904404"), new vf.g("mchost/compat/DeferredMainHttpActivation.class", "08ba4a0d35973be1ee4006898e5ffa66e28c4f462af886d2c6f9b179e96f1b20"));

    /* JADX WARN: Code duplicated, block: B:281:0x05d5 A[Catch: all -> 0x0131, TRY_ENTER, TryCatch #8 {all -> 0x0131, blocks: (B:55:0x010c, B:56:0x0117, B:59:0x011f, B:61:0x012b, B:64:0x0135, B:65:0x013a, B:66:0x013b, B:68:0x0143, B:281:0x05d5, B:282:0x05da), top: B:305:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:287:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:289:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:305:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x00df A[EDGE_INSN: B:329:0x00df->B:48:0x00df BREAK  A[LOOP:2: B:41:0x00bb->B:332:0x00bb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x011f A[Catch: all -> 0x0131, TryCatch #8 {all -> 0x0131, blocks: (B:55:0x010c, B:56:0x0117, B:59:0x011f, B:61:0x012b, B:64:0x0135, B:65:0x013a, B:66:0x013b, B:68:0x0143, B:281:0x05d5, B:282:0x05da), top: B:305:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x012b A[Catch: all -> 0x0131, LOOP:3: B:56:0x0117->B:61:0x012b, LOOP_END, TryCatch #8 {all -> 0x0131, blocks: (B:55:0x010c, B:56:0x0117, B:59:0x011f, B:61:0x012b, B:64:0x0135, B:65:0x013a, B:66:0x013b, B:68:0x0143, B:281:0x05d5, B:282:0x05da), top: B:305:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0143 A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #8 {all -> 0x0131, blocks: (B:55:0x010c, B:56:0x0117, B:59:0x011f, B:61:0x012b, B:64:0x0135, B:65:0x013a, B:66:0x013b, B:68:0x0143, B:281:0x05d5, B:282:0x05da), top: B:305:0x010c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static List a(File file, String mc2, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        ArrayList arrayList;
        int size;
        int i10;
        long j;
        LinkedHashMap linkedHashMapC;
        InputStream resourceAsStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i11;
        byte[] original;
        Throwable th2;
        Throwable th3;
        long j10;
        File file2;
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (b(mc2, q7Var, str, i4)) {
            File file3 = new File(file, "mods");
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file3.isDirectory() && !Files.isSymbolicLink(file3.toPath()) && kotlin.jvm.internal.m.a(file3.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file3.listFiles()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file4 : fileArrListFiles) {
                    if (a4.a.w(file4, file4, "jar")) {
                        arrayList2.add(file4);
                    }
                }
                int size2 = arrayList2.size();
                if (1 <= size2 && size2 < 513) {
                    if (arrayList2.isEmpty()) {
                        arrayList = new ArrayList();
                        size = arrayList2.size();
                        i10 = 0;
                        while (true) {
                            j = 1267268;
                            if (i10 < size) {
                                break;
                            }
                            Object obj = arrayList2.get(i10);
                            i10++;
                            file2 = (File) obj;
                            if (file2.length() != 1267268 && a4.a.y(file2, "SHA-256", "74ea5184976febbddd65d070237e27ffedfd033bc09e0c9664bdf4f1c684cd32")) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() == 1) {
                            File file5 = (File) wf.m.E0(arrayList);
                            kotlin.jvm.internal.m.c(file5);
                            linkedHashMapC = c(hg.l.y(file5));
                            if (linkedHashMapC.size() == 19) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            resourceAsStream = bh.class.getResourceAsStream("/mchost-compat/reviewed-mainhttp-317.jar");
                            if (resourceAsStream != null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                bArr = new byte[8192];
                                while (true) {
                                    i11 = resourceAsStream.read(bArr);
                                    if (i11 >= 0) {
                                        if (i11 > 0) {
                                            j10 = j;
                                            if (byteArrayOutputStream.size() + i11 <= 2097152) {
                                                byteArrayOutputStream.write(bArr, 0, i11);
                                                j = j10;
                                            }
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    long j11 = j;
                                    if (byteArrayOutputStream.size() > 0) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    resourceAsStream.close();
                                    original = (byte[]) wf.z.m0("META-INF/jars/libjf-mainhttp-v0-3.17.0.jar", linkedHashMapC);
                                    kotlin.jvm.internal.m.c(byteArray);
                                    kotlin.jvm.internal.m.f(original, "original");
                                    if (kotlin.jvm.internal.m.a(d(original), "d0ea998f301da7003ccb362dd685fbfd121d6e204095208727f3d4209976f4e3") || !kotlin.jvm.internal.m.a(d(byteArray), "9a8e810c9e88ff355dd812f1e42172591e06bb4b1cb86ce0c4ae09f24a7ce11a")) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    LinkedHashMap linkedHashMapC2 = c(original);
                                    LinkedHashMap linkedHashMapC3 = c(byteArray);
                                    if (linkedHashMapC2.size() == 25) {
                                        Set setKeySet = linkedHashMapC3.keySet();
                                        Set setKeySet2 = linkedHashMapC2.keySet();
                                        ?? r16 = f3316b;
                                        if (kotlin.jvm.internal.m.a(setKeySet, wf.d0.H(setKeySet2, r16.keySet()))) {
                                            Iterator it = linkedHashMapC2.entrySet().iterator();
                                            while (true) {
                                                boolean zHasNext = it.hasNext();
                                                ?? r12 = f3315a;
                                                if (zHasNext) {
                                                    Map.Entry entry = (Map.Entry) it.next();
                                                    String str2 = (String) entry.getKey();
                                                    byte[] bArr2 = (byte[]) entry.getValue();
                                                    vf.g gVar = (vf.g) r12.get(str2);
                                                    if (gVar == null) {
                                                        if (!Arrays.equals(bArr2, (byte[]) wf.z.m0(str2, linkedHashMapC3))) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                    } else if (!kotlin.jvm.internal.m.a(d(bArr2), gVar.f34445a) || !kotlin.jvm.internal.m.a(d((byte[]) wf.z.m0(str2, linkedHashMapC3)), gVar.f34446b)) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                } else {
                                                    for (Map.Entry entry2 : r16.entrySet()) {
                                                        if (!kotlin.jvm.internal.m.a(d((byte[]) wf.z.m0((String) entry2.getKey(), linkedHashMapC3)), (String) entry2.getValue())) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                    }
                                                    File file6 = new File(file, ".mchost-compat-backups");
                                                    if (Files.isSymbolicLink(file6.toPath()) || !kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    if (!file6.isDirectory() && !file6.mkdir()) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    File file7 = new File(file6, "74ea5184976febbddd65d070237e27ffedfd033bc09e0c9664bdf4f1c684cd32.jar.original");
                                                    if (Files.isSymbolicLink(file7.toPath()) || !kotlin.jvm.internal.m.a(file7.getCanonicalFile().getParentFile(), file6.getCanonicalFile())) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    if (!file7.exists()) {
                                                        if (!file7.createNewFile()) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file7);
                                                        try {
                                                            FileInputStream fileInputStream = new FileInputStream(file5);
                                                            try {
                                                                s5.r.g(fileInputStream, fileOutputStream, 8192);
                                                                fileInputStream.close();
                                                                fileOutputStream.getFD().sync();
                                                                fileOutputStream.close();
                                                            } catch (Throwable th4) {
                                                                try {
                                                                    throw th4;
                                                                } catch (Throwable th5) {
                                                                    v6.a.e(fileInputStream, th4);
                                                                    throw th5;
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            try {
                                                                throw th6;
                                                            } catch (Throwable th7) {
                                                                v6.a.e(fileOutputStream, th6);
                                                                throw th7;
                                                            }
                                                        }
                                                    }
                                                    if (!file7.isFile() || file7.length() != j11 || !a4.a.y(file7, "SHA-256", "74ea5184976febbddd65d070237e27ffedfd033bc09e0c9664bdf4f1c684cd32")) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
                                                    if (iJ0 < 16) {
                                                        iJ0 = 16;
                                                    }
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                                                    int size3 = arrayList2.size();
                                                    int i12 = 0;
                                                    while (i12 < size3) {
                                                        Object obj2 = arrayList2.get(i12);
                                                        i12++;
                                                        File file8 = (File) obj2;
                                                        a4.a.p(file8, file8, "SHA-256", linkedHashMap, obj2);
                                                    }
                                                    File file9 = Files.createTempFile(file3.toPath(), "mchost-mainhttp-", ".part", new FileAttribute[0]).toFile();
                                                    try {
                                                        ?? fileOutputStream2 = new FileOutputStream(file9);
                                                        try {
                                                            try {
                                                                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream2);
                                                                try {
                                                                    try {
                                                                        ZipFile zipFile = new ZipFile(file5);
                                                                        try {
                                                                            zipOutputStream.setComment(zipFile.getComment());
                                                                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                                                            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                                                                            fileOutputStream2 = fileOutputStream2;
                                                                            for (ZipEntry zipEntry : (rg.a) rg.l.B(new h1.g0(enumerationEntries))) {
                                                                                LinkedHashMap linkedHashMap2 = linkedHashMap;
                                                                                LinkedHashMap linkedHashMap3 = linkedHashMapC;
                                                                                ZipEntry zipEntry2 = new ZipEntry(zipEntry.getName());
                                                                                File file10 = file5;
                                                                                r16 = fileOutputStream2;
                                                                                try {
                                                                                    zipEntry2.setTime(zipEntry.getTime());
                                                                                    zipEntry2.setComment(zipEntry.getComment());
                                                                                    zipEntry2.setExtra(zipEntry.getExtra());
                                                                                    zipOutputStream.putNextEntry(zipEntry2);
                                                                                    if (kotlin.jvm.internal.m.a(zipEntry.getName(), "META-INF/jars/libjf-mainhttp-v0-3.17.0.jar")) {
                                                                                        zipOutputStream.write(byteArray);
                                                                                    } else {
                                                                                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                                                                                        try {
                                                                                            kotlin.jvm.internal.m.c(inputStream);
                                                                                            s5.r.g(inputStream, zipOutputStream, 8192);
                                                                                            inputStream.close();
                                                                                        } catch (Throwable th8) {
                                                                                            try {
                                                                                                throw th8;
                                                                                            } catch (Throwable th9) {
                                                                                                v6.a.e(inputStream, th8);
                                                                                                throw th9;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    zipOutputStream.closeEntry();
                                                                                    linkedHashMap = linkedHashMap2;
                                                                                    file5 = file10;
                                                                                    fileOutputStream2 = r16;
                                                                                    linkedHashMapC = linkedHashMap3;
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    Throwable th11 = th;
                                                                                    try {
                                                                                        throw th11;
                                                                                    } catch (Throwable th12) {
                                                                                        v6.a.e(zipFile, th11);
                                                                                        throw th12;
                                                                                    }
                                                                                }
                                                                            }
                                                                            ?? r17 = fileOutputStream2;
                                                                            LinkedHashMap linkedHashMap4 = linkedHashMap;
                                                                            LinkedHashMap linkedHashMap5 = linkedHashMapC;
                                                                            File file11 = file5;
                                                                            zipFile.close();
                                                                            zipOutputStream.finish();
                                                                            r17.getFD().sync();
                                                                            zipOutputStream.close();
                                                                            r17.close();
                                                                            kotlin.jvm.internal.m.c(file9);
                                                                            LinkedHashMap linkedHashMapC4 = c(hg.l.y(file9));
                                                                            if (!kotlin.jvm.internal.m.a(linkedHashMapC4.keySet(), linkedHashMap5.keySet())) {
                                                                                throw new IllegalArgumentException("Failed requirement.");
                                                                            }
                                                                            for (Map.Entry entry3 : linkedHashMap5.entrySet()) {
                                                                                String str3 = (String) entry3.getKey();
                                                                                byte[] bArr3 = (byte[]) entry3.getValue();
                                                                                byte[] bArr4 = (byte[]) wf.z.m0(str3, linkedHashMapC4);
                                                                                if (kotlin.jvm.internal.m.a(str3, "META-INF/jars/libjf-mainhttp-v0-3.17.0.jar")) {
                                                                                    bArr3 = byteArray;
                                                                                }
                                                                                if (!Arrays.equals(bArr4, bArr3)) {
                                                                                    throw new IllegalArgumentException("Failed requirement.");
                                                                                }
                                                                            }
                                                                            int i13 = 8;
                                                                            if (!linkedHashMap4.isEmpty()) {
                                                                                for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
                                                                                    File file12 = (File) entry4.getKey();
                                                                                    String str4 = (String) entry4.getValue();
                                                                                    kotlin.jvm.internal.m.c(file12);
                                                                                    if (!kotlin.jvm.internal.m.a(d.m(file12, "SHA-256", new af.w0(i13)), str4)) {
                                                                                        throw new IllegalArgumentException("Failed requirement.");
                                                                                    }
                                                                                }
                                                                            }
                                                                            String strM = d.m(file9, "SHA-256", new af.w0(i13));
                                                                            Files.move(file9.toPath(), file11.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                                                            if (kotlin.jvm.internal.m.a(d.m(file11, "SHA-256", new af.w0(i13)), strM)) {
                                                                                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                                                                for (Map.Entry entry5 : linkedHashMap4.entrySet()) {
                                                                                    if (!kotlin.jvm.internal.m.a((File) entry5.getKey(), file11)) {
                                                                                        linkedHashMap6.put(entry5.getKey(), entry5.getValue());
                                                                                    }
                                                                                }
                                                                                if (!linkedHashMap6.isEmpty()) {
                                                                                    for (Map.Entry entry6 : linkedHashMap6.entrySet()) {
                                                                                        File file13 = (File) entry6.getKey();
                                                                                        String str5 = (String) entry6.getValue();
                                                                                        kotlin.jvm.internal.m.c(file13);
                                                                                        if (kotlin.jvm.internal.m.a(d.m(file13, "SHA-256", new af.w0(i13)), str5)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                String strW = hg.l.w(hg.l.B(file7, file));
                                                                                ArrayList arrayList3 = new ArrayList(r12.size());
                                                                                for (Map.Entry entry7 : r12.entrySet()) {
                                                                                    String str6 = (String) entry7.getKey();
                                                                                    vf.g gVar2 = (vf.g) entry7.getValue();
                                                                                    arrayList3.add(new vf(str6, (String) gVar2.f34445a, (String) gVar2.f34446b));
                                                                                }
                                                                                List listE = th.E(new wf("reviewed-mainhttp-activation-order-317", "74ea5184976febbddd65d070237e27ffedfd033bc09e0c9664bdf4f1c684cd32", strM, strW, arrayList3, true, 0, true));
                                                                                if (!file9.exists() || file9.delete()) {
                                                                                    return listE;
                                                                                }
                                                                                throw new IllegalArgumentException("Failed requirement.");
                                                                            }
                                                                            throw new IllegalArgumentException("Failed requirement.");
                                                                        } catch (Throwable th13) {
                                                                            th = th13;
                                                                            r16 = fileOutputStream2;
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                        th3 = th;
                                                                        try {
                                                                            throw th3;
                                                                        } catch (Throwable th15) {
                                                                            v6.a.e(zipOutputStream, th3);
                                                                            throw th15;
                                                                        }
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                    r16 = fileOutputStream2;
                                                                    th3 = th;
                                                                    throw th3;
                                                                }
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                th2 = th;
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th18) {
                                                                    v6.a.e(r16, th2);
                                                                    throw th18;
                                                                }
                                                            }
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            r16 = fileOutputStream2;
                                                            th2 = th;
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th20) {
                                                        if (!file9.exists() || file9.delete()) {
                                                            throw th20;
                                                        }
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            } catch (Throwable th21) {
                                try {
                                    throw th21;
                                } catch (Throwable th22) {
                                    v6.a.e(resourceAsStream, th21);
                                    throw th22;
                                }
                            }
                        }
                    } else {
                        int size4 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj3 = arrayList2.get(i14);
                            i14++;
                            File file14 = (File) obj3;
                            if (!file14.isFile() || Files.isSymbolicLink(file14.toPath()) || !kotlin.jvm.internal.m.a(file14.getCanonicalFile().getParentFile(), file3.getCanonicalFile())) {
                            }
                        }
                        arrayList = new ArrayList();
                        size = arrayList2.size();
                        i10 = 0;
                        while (true) {
                            j = 1267268;
                            if (i10 < size) {
                                break;
                                break;
                            }
                            Object obj4 = arrayList2.get(i10);
                            i10++;
                            file2 = (File) obj4;
                            if (file2.length() != 1267268) {
                            }
                        }
                        if (arrayList.size() == 1) {
                            File file15 = (File) wf.m.E0(arrayList);
                            kotlin.jvm.internal.m.c(file15);
                            linkedHashMapC = c(hg.l.y(file15));
                            if (linkedHashMapC.size() == 19) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            resourceAsStream = bh.class.getResourceAsStream("/mchost-compat/reviewed-mainhttp-317.jar");
                            if (resourceAsStream != null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bArr = new byte[8192];
                            while (true) {
                                i11 = resourceAsStream.read(bArr);
                                if (i11 >= 0) {
                                    if (i11 > 0) {
                                        j10 = j;
                                        if (byteArrayOutputStream.size() + i11 <= 2097152) {
                                            byteArrayOutputStream.write(bArr, 0, i11);
                                            j = j10;
                                        }
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                long j12 = j;
                                if (byteArrayOutputStream.size() > 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                                resourceAsStream.close();
                                original = (byte[]) wf.z.m0("META-INF/jars/libjf-mainhttp-v0-3.17.0.jar", linkedHashMapC);
                                kotlin.jvm.internal.m.c(byteArray2);
                                kotlin.jvm.internal.m.f(original, "original");
                                if (kotlin.jvm.internal.m.a(d(original), "d0ea998f301da7003ccb362dd685fbfd121d6e204095208727f3d4209976f4e3")) {
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }

    public static boolean b(String mc2, q7 q7Var, String version, int i4) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        kotlin.jvm.internal.m.f(version, "version");
        return mc2.equals("1.21") && q7Var == q7.f4674c && version.equals("0.16.10") && i4 == 21;
    }

    public static LinkedHashMap c(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (1 > length || length >= 2097153) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
        int i4 = 0;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return linkedHashMap;
                }
                String name = nextEntry.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                sj.p(sg.k.C0(name, "/"));
                if (linkedHashMap.containsKey(nextEntry.getName()) || linkedHashMap.size() >= 128) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String name2 = nextEntry.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                Locale ROOT = Locale.ROOT;
                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                String upperCase = name2.toUpperCase(ROOT);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                if (sg.r.Y(upperCase, "META-INF/", false)) {
                    List listF = th.F(".SF", ".RSA", ".DSA", ".EC");
                    if (!listF.isEmpty()) {
                        Iterator it = listF.iterator();
                        while (it.hasNext()) {
                            if (sg.r.P(upperCase, (String) it.next(), false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int i10 = zipInputStream.read(bArr2);
                    if (i10 >= 0) {
                        if (i10 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i4 += i10;
                        if (i4 > 8388608 || byteArrayOutputStream.size() + i10 > 2097152) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byteArrayOutputStream.write(bArr2, 0, i10);
                    }
                }
                linkedHashMap.put(nextEntry.getName(), byteArrayOutputStream.toByteArray());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(zipInputStream, th2);
                    throw th3;
                }
            }
        }
    }

    public static String d(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(10), 30);
    }
}
