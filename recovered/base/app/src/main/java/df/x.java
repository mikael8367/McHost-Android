package df;

import cf.th;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f20266a = th.F(new w("5.12.1", "91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3", "db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4", "libmchost-jna-5.12.1.so"), new w("5.14.0", "34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6", "e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f", "libmchost-jna-5.14.0.so"), new w("5.17.0", "b3a9408e7c51e08ef0e3bfcc08f443f6ec0f6191ba8cd7c18d53d2b22e5bdbc0", "abc26e994517bcaa3309acdb0a27373864086c7569c89d3087b8626fada9ef06", "libmchost-jna-5.17.0.so"));

    public static final byte[] a(ZipFile zipFile, String str, int i4) throws IOException {
        int i10;
        ZipEntry entry = zipFile.getEntry(str);
        if (entry == null) {
            throw new IllegalStateException("Missing bundled JNA metadata");
        }
        long j = i4;
        long size = entry.getSize();
        if (1 > size || size > j) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        InputStream inputStream = zipFile.getInputStream(entry);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (byteArrayOutputStream.size() <= i4 && (i10 = inputStream.read(bArr, 0, Math.min(8192, (i4 + 1) - byteArrayOutputStream.size()))) >= 0) {
                byteArrayOutputStream.write(bArr, 0, i10);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray.length > i4 || byteArray.length != entry.getSize()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            v6.a.e(inputStream, null);
            return byteArray;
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
