package cf;

import com.google.android.gms.internal.ads.zr0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lg implements com.google.android.gms.internal.ads.g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4267d;

    public /* synthetic */ lg(int i4) {
        this.f4264a = i4;
    }

    public static byte[] b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i4 = inputStream.read(bArr);
            if (i4 < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (i4 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (byteArrayOutputStream.size() + i4 > 16777216) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            byteArrayOutputStream.write(bArr, 0, i4);
        }
    }

    public boolean a(int i4, byte[] bArr) throws IOException {
        if (i4 <= 4) {
            int i10 = this.f4267d + 1;
            this.f4267d = i10;
            if (i10 <= 256 && bArr.length <= 16777216) {
                long length = this.f4266c + ((long) bArr.length);
                this.f4266c = length;
                if (length > 67108864) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
                try {
                    HashSet hashSet = new HashSet();
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            zipInputStream.close();
                            return false;
                        }
                        if (!hashSet.add(nextEntry.getName())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i11 = this.f4265b + 1;
                        this.f4265b = i11;
                        if (i11 > 100000) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (kotlin.jvm.internal.m.a(nextEntry.getName(), "com/mojang/text2speech/Narrator.class")) {
                            zipInputStream.close();
                            return true;
                        }
                        String name = nextEntry.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.P(name, ".jar", true)) {
                            if (a(i4 + 1, b(zipInputStream))) {
                                zipInputStream.close();
                                return true;
                            }
                        } else {
                            long length2 = this.f4266c + ((long) b(zipInputStream).length);
                            this.f4266c = length2;
                            if (length2 > 67108864) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        }
                        zipInputStream.closeEntry();
                    }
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
        throw new IllegalArgumentException("Failed requirement.");
    }

    public boolean c(File file) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            if (zipFile.size() > 30000) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            HashSet hashSet = new HashSet();
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
            for (ZipEntry zipEntry : (rg.a) rg.l.B(new h1.g0(enumerationEntries))) {
                if (!hashSet.add(zipEntry.getName())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String name = zipEntry.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                long size = zipEntry.getSize();
                int i4 = this.f4265b + 1;
                this.f4265b = i4;
                if (i4 > 100000 || size < 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (name.equals("com/mojang/text2speech/Narrator.class")) {
                    zipFile.close();
                    return true;
                }
                String name2 = zipEntry.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                if (sg.r.P(name2, ".jar", true)) {
                    long size2 = zipEntry.getSize();
                    if (1 > size2 || size2 >= 16777217) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    try {
                        kotlin.jvm.internal.m.c(inputStream);
                        byte[] bArrB = b(inputStream);
                        inputStream.close();
                        if (bArrB.length != zipEntry.getSize()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        CRC32 crc32 = new CRC32();
                        crc32.update(bArrB);
                        if (crc32.getValue() != zipEntry.getCrc()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (a(1, bArrB)) {
                            zipFile.close();
                            return true;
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
            zipFile.close();
            return false;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(zipFile, th4);
                throw th5;
            }
        }
    }

    public String toString() {
        switch (this.f4264a) {
            case 1:
                String strA = zr0.a(this.f4265b);
                int length = strA.length();
                long j = this.f4266c;
                int length2 = String.valueOf(j).length();
                int i4 = this.f4267d;
                StringBuilder sb2 = new StringBuilder(a4.a.b(length, 29, length2, 16, String.valueOf(i4).length()) + 1);
                sb2.append("AtomSizeTooSmall{type=");
                sb2.append(strA);
                sb2.append(", size=");
                sb2.append(j);
                sb2.append(", minHeaderSize=");
                sb2.append(i4);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public lg(int i4, long j, int i10) {
        this.f4264a = 1;
        this.f4265b = i4;
        this.f4266c = j;
        this.f4267d = i10;
    }
}
