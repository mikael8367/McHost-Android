package df;

import cf.n5;
import cf.oj;
import cf.t5;
import cf.v5;
import com.google.protobuf.CodedOutputStream;
import java.io.File;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f19915a = wf.z.p0(new vf.g("dh_sqlite/core/NativeDB.class", "4153d9b6a1650be8bac41b2d69da25fa2adb71d20f715438d85401e8426d914a"), new vf.g("dh_sqlite/core/DB.class", "3f316361c4eed1bf8e1c4eab2976683c5570db80c1b42ac74aa1cabb2d8901bd"), new vf.g("dh_sqlite/SQLiteJDBCLoader.class", "43b9e4ae8b796b9dcd5c17fae2f30b37c613cdb226139f1d35a1ee7c8333289e"), new vf.g("dh_sqlite/JDBC.class", "ea03fc5196b151d058882947f00dac8647959affa613a568b04ea9ebe9f20382"), new vf.g("dh_sqlite/util/OSInfo.class", "15662baed57d3933e853355436e4af1b83f17a8799c86d6fa1deb6b445638a1f"), new vf.g("sqlite-jdbc.properties", "15a23c726f3876dbb31fea3482d5a12077678fac3d8055bf3fac3f4f9d9365fa"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f19916b = wf.z.p0(new vf.g("dhcomgithubluben/zstd/Zstd.class", "4f47951658b97a12390893bcfef491628840bd07763b7660efc05cd4f33fc366"), new vf.g("dhcomgithubluben/zstd/ZstdCompressCtx.class", "a16aba31b29a4febc9c42d63b3ef449d36b739116297bc473cc92b7e6ca89a1b"), new vf.g("dhcomgithubluben/zstd/ZstdDecompressCtx.class", "75fc1b031a32d23f3805bf927deb7365744f4747a540030652387e760bb6c7b1"), new vf.g("dhcomgithubluben/zstd/ZstdDictCompress.class", "30ea279718bdcec13a0bf881b0f09f4e14428a4b5900ea477809aeb79218eaf5"), new vf.g("dhcomgithubluben/zstd/ZstdDictDecompress.class", "ab8abc6e7def0badc088466d225651433bc87b0abb47d01f0c851778b6693096"), new vf.g("dhcomgithubluben/zstd/ZstdOutputStreamNoFinalizer.class", "dd2adaab81aee8339b48754221b05502ae42b5e3a48f82d24cc2929b18a5768a"), new vf.g("dhcomgithubluben/zstd/ZstdInputStreamNoFinalizer.class", "3514fe7040988a37b7eba85cb53e553870620d48c939ef4f1cad4e9e9a6bd21a"), new vf.g("dhcomgithubluben/zstd/ZstdDirectBufferCompressingStreamNoFinalizer.class", "78b61663b67523dd5b15520e40ce99cbc30a3a668f36c5c6390fba634306fe50"), new vf.g("dhcomgithubluben/zstd/ZstdDirectBufferDecompressingStreamNoFinalizer.class", "bb0306c58b9bbca14f413c859dac9745a23a2d57d4920c886e7e769722865cc5"), new vf.g("dhcomgithubluben/zstd/util/Native.class", "d00747c6f58a72f79e6f71a5fe5ccd950e08d39030b0428293e8a575e485452e"));

    /* JADX WARN: Code duplicated, block: B:107:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x017d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00e2 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0117 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:4:0x000b, B:6:0x0015, B:10:0x0024, B:12:0x0028, B:13:0x0034, B:14:0x003b, B:17:0x003f, B:18:0x0043, B:19:0x005d, B:21:0x0064, B:23:0x0077, B:26:0x0087, B:28:0x0091, B:30:0x00a1, B:32:0x00a7, B:34:0x00b2, B:35:0x00b6, B:37:0x00c0, B:49:0x00ed, B:50:0x00f5, B:52:0x00fb, B:54:0x0113, B:55:0x0117, B:59:0x0126, B:67:0x0140, B:73:0x014a, B:75:0x0156, B:77:0x0174, B:81:0x0179, B:82:0x017c, B:83:0x017d, B:84:0x0180, B:40:0x00ca, B:41:0x00ce, B:43:0x00d4, B:48:0x00e9, B:46:0x00e3, B:61:0x0132, B:62:0x0135, B:64:0x013b, B:66:0x013e, B:71:0x0146, B:79:0x0177), top: B:104:0x000b, outer: #4, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    public static h0 a(File file, String str, Map pins) {
        Object objI;
        HashMap map;
        boolean z2;
        Set setKeySet;
        Iterator it;
        Integer num;
        Iterator it2;
        ZipEntry zipEntryI;
        long size;
        String name;
        Integer num2;
        int iIntValue;
        String name2;
        kotlin.jvm.internal.m.f(pins, "pins");
        try {
            v5 v5VarP = t5.p(file);
            try {
                if (v5VarP.X() > 65536) {
                    long length = file.length();
                    if (1 > length || length >= 268435457) {
                        objI = h0.f19897c;
                    } else {
                        ZipFile zipFile = v5VarP.f5068a;
                        if (zipFile == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        cf.v.E(zipFile.size(), zipFile.entries());
                        map = new HashMap();
                        z2 = false;
                        for (ZipEntry zipEntry : (rg.a) rg.l.B(new h1.g0(v5VarP.k()))) {
                            name = zipEntry.getName();
                            kotlin.jvm.internal.m.e(name, "getName(...)");
                            if (sg.r.Y(name, str, false)) {
                                name2 = zipEntry.getName();
                                kotlin.jvm.internal.m.e(name2, "getName(...)");
                                if (sg.r.P(name2, ".class", false)) {
                                    z2 = true;
                                }
                            }
                            if (pins.containsKey(zipEntry.getName())) {
                                String name3 = zipEntry.getName();
                                num2 = (Integer) map.get(zipEntry.getName());
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                map.put(name3, Integer.valueOf(iIntValue + 1));
                            }
                        }
                        if (!z2) {
                            setKeySet = pins.keySet();
                            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        num = (Integer) map.get((String) it.next());
                                        if (num == null && num.intValue() == 1) {
                                        }
                                        objI = h0.f19897c;
                                    }
                                }
                            }
                            it2 = pins.entrySet().iterator();
                            loop1: while (true) {
                                if (!it2.hasNext()) {
                                    objI = h0.f19896b;
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it2.next();
                                String str2 = (String) entry.getKey();
                                String str3 = (String) entry.getValue();
                                zipEntryI = v5VarP.I(str2);
                                if (zipEntryI == null) {
                                    objI = h0.f19897c;
                                    break;
                                }
                                size = zipEntryI.getSize();
                                if (1 <= size || size >= 65537) {
                                    objI = h0.f19897c;
                                    break;
                                }
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                InputStream inputStreamQ = v5VarP.Q(zipEntryI);
                                try {
                                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                    int i4 = 0;
                                    while (true) {
                                        int i10 = inputStreamQ.read(bArr);
                                        if (i10 >= 0) {
                                            i4 += i10;
                                            if (i4 > 65536) {
                                                objI = h0.f19897c;
                                                inputStreamQ.close();
                                                break loop1;
                                            }
                                            messageDigest.update(bArr, 0, i10);
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                v6.a.e(v5VarP, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                    inputStreamQ.close();
                                    if (i4 == zipEntryI.getSize()) {
                                        byte[] bArrDigest = messageDigest.digest();
                                        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                        if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new oj(23), 30), str3)) {
                                        }
                                    }
                                    objI = h0.f19897c;
                                    break;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        v6.a.e(inputStreamQ, th3);
                                        throw th4;
                                    }
                                }
                            }
                        }
                        objI = h0.f19895a;
                    }
                    v5VarP.close();
                } else {
                    map = new HashMap();
                    z2 = false;
                    while (r2.hasNext()) {
                        name = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.Y(name, str, false)) {
                            name2 = zipEntry.getName();
                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                            if (sg.r.P(name2, ".class", false)) {
                                z2 = true;
                            }
                        }
                        if (pins.containsKey(zipEntry.getName())) {
                            String name4 = zipEntry.getName();
                            num2 = (Integer) map.get(zipEntry.getName());
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            map.put(name4, Integer.valueOf(iIntValue + 1));
                        }
                    }
                    if (!z2) {
                        setKeySet = pins.keySet();
                        if (!(setKeySet instanceof Collection)) {
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    it2 = pins.entrySet().iterator();
                                    loop1: while (true) {
                                        if (!it2.hasNext()) {
                                            objI = h0.f19896b;
                                            break;
                                        }
                                        Map.Entry entry2 = (Map.Entry) it2.next();
                                        String str4 = (String) entry2.getKey();
                                        String str5 = (String) entry2.getValue();
                                        zipEntryI = v5VarP.I(str4);
                                        if (zipEntryI == null) {
                                            size = zipEntryI.getSize();
                                            if (1 <= size) {
                                            }
                                            objI = h0.f19897c;
                                            break;
                                        }
                                        objI = h0.f19897c;
                                        break;
                                    }
                                }
                                num = (Integer) map.get((String) it.next());
                                if (num == null) {
                                }
                                objI = h0.f19897c;
                            }
                        } else {
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    it2 = pins.entrySet().iterator();
                                    loop1: while (true) {
                                        if (!it2.hasNext()) {
                                            objI = h0.f19896b;
                                            break;
                                        }
                                        Map.Entry entry3 = (Map.Entry) it2.next();
                                        String str6 = (String) entry3.getKey();
                                        String str7 = (String) entry3.getValue();
                                        zipEntryI = v5VarP.I(str6);
                                        if (zipEntryI == null) {
                                            size = zipEntryI.getSize();
                                            if (1 <= size) {
                                            }
                                            objI = h0.f19897c;
                                            break;
                                        }
                                        objI = h0.f19897c;
                                        break;
                                    }
                                }
                                num = (Integer) map.get((String) it.next());
                                if (num == null) {
                                }
                                objI = h0.f19897c;
                            }
                        }
                    } else {
                        objI = h0.f19895a;
                    }
                    v5VarP.close();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
        Object obj = h0.f19897c;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return (h0) objI;
    }
}
