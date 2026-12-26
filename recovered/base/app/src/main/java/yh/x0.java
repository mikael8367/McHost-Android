package yh;

import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f36784a = b(2162688);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f36785b = 0;

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public static long b(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static String c(a aVar, byte[] bArr) {
        if (aVar != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == aVar.f36656a) {
                try {
                    k kVar = j0.f36714a;
                    byte[] bArr2 = aVar.f36657b;
                    return kVar.a(bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : null);
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    public static void d(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i4 = 0; i4 < bArr.length / 2; i4++) {
            byte b10 = bArr[i4];
            int i10 = length - i4;
            bArr[i4] = bArr[i10];
            bArr[i10] = b10;
        }
    }

    public static boolean e(p0 p0Var) {
        int i4 = p0Var.f36740a;
        if (i4 != 0) {
            Map map = u0.f36768b;
            if (i4 != 1) {
                Map map2 = u0.f36768b;
                if (i4 != 6 && i4 != 8) {
                    Map map3 = u0.f36768b;
                    if (i4 != 9) {
                        Map map4 = u0.f36768b;
                        if (i4 != 12) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static byte f(int i4) {
        if (i4 > 255 || i4 < 0) {
            throw new IllegalArgumentException(s.f0.n("Can only convert non-negative integers between [0,255] to byte: [", i4, "]"));
        }
        return i4 < 128 ? (byte) i4 : (byte) (i4 - 256);
    }
}
