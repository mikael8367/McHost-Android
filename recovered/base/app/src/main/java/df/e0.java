package df;

import cf.oj;
import com.google.protobuf.CodedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f19824a = wf.l.W(new String[]{"b5360f21dcd9739a636a7aea6c54523d97b4d52679acab9bd4fc09c513ac5127", "3b98b2320369a7e7e6b79afa69bc20eb6c235fb2246b672045cfe4e3a52b19e0"});

    public static String a(byte[] bArr) {
        return wf.l.N(bArr, "", new oj(21), 30);
    }

    public static final byte[] b(ZipFile zipFile, String str, int i4) throws IOException {
        ZipEntry entry = zipFile.getEntry(str);
        if (entry == null) {
            throw new IllegalStateException("Missing entry");
        }
        if (!entry.isDirectory()) {
            long j = i4;
            long size = entry.getSize();
            if (1 <= size && size <= j) {
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                    while (true) {
                        int i10 = inputStream.read(bArr);
                        if (i10 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStream.close();
                            if (byteArray.length == entry.getSize()) {
                                CRC32 crc32 = new CRC32();
                                crc32.update(byteArray);
                                if (crc32.getValue() == entry.getCrc()) {
                                    return byteArray;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (byteArrayOutputStream.size() + i10 > i4) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStream, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final String c(kotlin.jvm.internal.b0 b0Var, File file, String str, ZipEntry zipEntry, int i4) {
        yh.o0 o0VarK = yh.s0.k();
        o0VarK.f21233e = new ei.a(file);
        yh.s0 s0VarX = o0VarK.x();
        try {
            yh.p0 p0VarI = s0VarX.I(str);
            if (p0VarI == null) {
                throw new IllegalStateException("Missing raw nested archive");
            }
            if (p0VarI.F.f36708c || !wf.l.W(new Integer[]{0, 8}).contains(Integer.valueOf(p0VarI.f36740a))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (p0VarI.f36741b != zipEntry.getSize() || p0VarI.getCompressedSize() != zipEntry.getCompressedSize() || p0VarI.getCrc() != zipEntry.getCrc()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
            ci.c cVarX = s0VarX.X(p0VarI);
            try {
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i10 = cVarX.read(bArr);
                    if (i10 < 0) {
                        cVarX.close();
                        if (j != p0VarI.getCompressedSize()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i4);
                        sb2.append('/');
                        sb2.append(p0VarI.f36740a);
                        sb2.append('/');
                        sb2.append(p0VarI.f36741b);
                        sb2.append('/');
                        sb2.append(p0VarI.getCrc());
                        sb2.append('/');
                        byte[] bArrDigest = messageDigest.digest();
                        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                        sb2.append(a(bArrDigest));
                        String string = sb2.toString();
                        s0VarX.close();
                        return string;
                    }
                    long j10 = i10;
                    j += j10;
                    b0Var.f26124a += j10;
                    if (j > p0VarI.getCompressedSize() || b0Var.f26124a > 134217728) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    messageDigest.update(bArr, 0, i10);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        v6.a.e(s0VarX, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(cVarX, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static final void d(kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.a0 a0Var2, LinkedHashSet linkedHashSet, kotlin.jvm.internal.b0 b0Var, kotlin.jvm.internal.b0 b0Var2, File file, int i4) throws IOException {
        Iterable iterableH;
        int i10;
        int i11;
        String str;
        File file2 = file;
        String str2 = "SHA-256";
        int i12 = 1;
        int i13 = a0Var.f26120a + 1;
        a0Var.f26120a = i13;
        if (i13 > 2048 || i4 > 8) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ZipFile zipFile = new ZipFile(file2);
        try {
            if (zipFile.size() > 65536) {
                long length = file2.length();
                if (1 > length || length >= 268435457) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Set nestedJars = (Set) cf.v.E(zipFile.size(), zipFile.entries()).f3707a;
                kotlin.jvm.internal.m.e(nestedJars, "nestedJars");
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                iterableH = wf.d0.H(nestedJars, rg.l.K(rg.l.J(rg.l.C(rg.l.G(rg.l.B(new h1.g0(enumerationEntries)), new oj(18)), new oj(19)), 106)));
            } else {
                Enumeration<? extends ZipEntry> enumerationEntries2 = zipFile.entries();
                kotlin.jvm.internal.m.e(enumerationEntries2, "entries(...)");
                List listK = rg.l.K(rg.l.G(rg.l.B(new h1.g0(enumerationEntries2)), new oj(20)));
                int size = listK.size();
                int size2 = wf.m.f0(listK).size();
                iterableH = listK;
                if (size != size2) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterableH.iterator();
            while (true) {
                i10 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str3 = (String) next;
                int i14 = i12;
                if (sg.r.Y(str3, "org/sqlite/", false) && sg.r.P(str3, ".class", false)) {
                    arrayList.add(next);
                }
                i12 = i14;
            }
            int i15 = i12;
            List<String> listG0 = wf.m.G0(arrayList);
            if (!listG0.isEmpty()) {
                if (listG0.size() == 105) {
                    int i16 = a0Var2.f26120a + 1;
                    a0Var2.f26120a = i16;
                    if (i16 == i15) {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        int length2 = 0;
                        for (String str4 : listG0) {
                            if (str4.length() <= 512) {
                                int i17 = 0;
                                while (true) {
                                    str = str2;
                                    if (i17 < str4.length()) {
                                        char cCharAt = str4.charAt(i17);
                                        if (cCharAt != 0 && cCharAt != '\n' && cCharAt != '\r') {
                                            i17++;
                                            str2 = str;
                                        }
                                    }
                                }
                                byte[] bArrB = b(zipFile, str4, 65536);
                                length2 += bArrB.length;
                                if (length2 > 1048576) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArrB);
                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                byte[] bytes = (str4 + (char) 0 + a(bArrDigest) + '\n').getBytes(sg.a.f32172a);
                                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                                messageDigest.update(bytes);
                                i10 = 0;
                                str2 = str;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i11 = i10;
                        Set set = f19824a;
                        byte[] bArrDigest2 = messageDigest.digest();
                        kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                        if (!set.contains(a(bArrDigest2))) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            i11 = 0;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterableH) {
                if (sg.r.P((String) obj, ".jar", true)) {
                    arrayList2.add(obj);
                }
            }
            int size3 = arrayList2.size();
            while (i11 < size3) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                String str5 = (String) obj2;
                ZipEntry entry = zipFile.getEntry(str5);
                if (i4 < 8) {
                    long size4 = entry.getSize();
                    if (1 <= size4 && size4 < 16777217) {
                        int i18 = i4 + 1;
                        String strC = c(b0Var2, file2, str5, entry, i18);
                        if (!linkedHashSet.contains(strC)) {
                            long size5 = b0Var.f26124a + entry.getSize();
                            b0Var.f26124a = size5;
                            if (size5 > 67108864) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            byte[] bArrB2 = b(zipFile, str5, 16777216);
                            File fileCreateTempFile = File.createTempFile("sqlite-abi-", ".jar");
                            int i19 = a0Var2.f26120a;
                            try {
                                kotlin.jvm.internal.m.c(fileCreateTempFile);
                                hg.l.G(fileCreateTempFile, bArrB2);
                                d(a0Var, a0Var2, linkedHashSet, b0Var, b0Var2, fileCreateTempFile, i18);
                                if (a0Var2.f26120a == i19) {
                                    if (linkedHashSet.size() >= 4096) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    linkedHashSet.add(strC);
                                }
                                fileCreateTempFile.delete();
                            } catch (Throwable th2) {
                                fileCreateTempFile.delete();
                                throw th2;
                            }
                        }
                        file2 = file;
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            zipFile.close();
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                v6.a.e(zipFile, th3);
                throw th4;
            }
        }
    }
}
