package q9;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f30380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f30385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30386h;

    /* JADX WARN: Illegal instructions before constructor call */
    public a0(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i4 = 0; i4 < cArr.length; i4++) {
            char c10 = cArr[i4];
            if (!(c10 < 128)) {
                throw new IllegalArgumentException(a.c("Non-ASCII character: %s", Character.valueOf(c10)));
            }
            if (!(bArr[c10] == -1)) {
                throw new IllegalArgumentException(a.c("Duplicate character: %s", Character.valueOf(c10)));
            }
            bArr[c10] = (byte) i4;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f30386h == a0Var.f30386h && Arrays.equals(this.f30380b, a0Var.f30380b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f30380b) + (true != this.f30386h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f30379a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[LOOP:0: B:16:0x005d->B:18:0x0061, LOOP_END] */
    public a0(String str, char[] cArr, byte[] bArr, boolean z2) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i4;
        this.f30379a = str;
        cArr.getClass();
        this.f30380b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (e0.f30395a[roundingMode.ordinal()]) {
                    case 1:
                        if (((length - 1) & length) != 0) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                    case 2:
                    case 3:
                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        this.f30382d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i10 = 1 << (3 - iNumberOfTrailingZeros);
                        this.f30383e = i10;
                        this.f30384f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                        this.f30381c = length - 1;
                        this.f30385g = bArr;
                        zArr = new boolean[i10];
                        for (i4 = 0; i4 < this.f30384f; i4++) {
                            int i11 = this.f30382d;
                            RoundingMode roundingMode2 = RoundingMode.CEILING;
                            zArr[a.a(i4 * 8, i11)] = true;
                        }
                        this.f30386h = z2;
                        return;
                    case 4:
                    case 5:
                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        this.f30382d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i12 = 1 << (3 - iNumberOfTrailingZeros2);
                        this.f30383e = i12;
                        this.f30384f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                        this.f30381c = length - 1;
                        this.f30385g = bArr;
                        zArr = new boolean[i12];
                        while (i4 < this.f30384f) {
                            int i13 = this.f30382d;
                            RoundingMode roundingMode3 = RoundingMode.CEILING;
                            zArr[a.a(i4 * 8, i13)] = true;
                        }
                        this.f30386h = z2;
                        return;
                    case 6:
                    case 7:
                    case 8:
                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                        this.f30382d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i14 = 1 << (3 - iNumberOfTrailingZeros3);
                        this.f30383e = i14;
                        this.f30384f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                        this.f30381c = length - 1;
                        this.f30385g = bArr;
                        zArr = new boolean[i14];
                        while (i4 < this.f30384f) {
                            int i15 = this.f30382d;
                            RoundingMode roundingMode4 = RoundingMode.CEILING;
                            zArr[a.a(i4 * 8, i15)] = true;
                        }
                        this.f30386h = z2;
                        return;
                    default:
                        throw new AssertionError();
                }
            } else {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException(l.c.e(cArr.length, "Illegal alphabet length "), e10);
        }
    }
}
