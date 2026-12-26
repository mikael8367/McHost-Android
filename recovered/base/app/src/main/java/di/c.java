package di;

import ci.e;
import java.io.File;
import java.io.InputStream;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f20336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f20337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f20338c;

    static {
        char c10 = File.separatorChar;
        f20336a = new byte[0];
        System.lineSeparator();
        d.f20340b.getClass();
        d.f20339a.getClass();
        f20337b = ThreadLocal.withInitial(new e(1));
        f20338c = new byte[8192];
        ThreadLocal.withInitial(new e(2));
    }

    public static long a(InputStream inputStream, long j, Supplier supplier) {
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "Skip count must be non-negative, actual: "));
        }
        long j10 = j;
        while (j10 > 0) {
            byte[] bArr = (byte[]) supplier.get();
            long j11 = inputStream.read(bArr, 0, (int) Math.min(j10, bArr.length));
            if (j11 < 0) {
                break;
            }
            j10 -= j11;
        }
        return j - j10;
    }
}
