package na;

import cf.ii;
import cf.sj;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f28424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28429g;

    public a(String str, char[] cArr) {
        this.f28423a = str;
        cArr.getClass();
        this.f28424b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iL = sj.l(length);
            this.f28426d = iL;
            int iMin = Math.min(8, Integer.lowestOneBit(iL));
            try {
                this.f28427e = 8 / iMin;
                this.f28428f = iL / iMin;
                this.f28425c = cArr.length - 1;
                byte[] bArr = new byte[128];
                Arrays.fill(bArr, (byte) -1);
                for (int i4 = 0; i4 < cArr.length; i4++) {
                    char c10 = cArr[i4];
                    if (!(c10 < 128)) {
                        throw new IllegalArgumentException(ii.s("Non-ASCII character: %s", Character.valueOf(c10)));
                    }
                    if (!(bArr[c10] == -1)) {
                        throw new IllegalArgumentException(ii.s("Duplicate character: %s", Character.valueOf(c10)));
                    }
                    bArr[c10] = (byte) i4;
                }
                this.f28429g = bArr;
                boolean[] zArr = new boolean[this.f28427e];
                for (int i10 = 0; i10 < this.f28428f; i10++) {
                    int i11 = this.f28426d;
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    zArr[sj.e(i10 * 8, i11)] = true;
                }
            } catch (ArithmeticException e10) {
                String str2 = new String(cArr);
                throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
            }
        } catch (ArithmeticException e11) {
            int length2 = cArr.length;
            StringBuilder sb2 = new StringBuilder(35);
            sb2.append("Illegal alphabet length ");
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString(), e11);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(this.f28424b, ((a) obj).f28424b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28424b);
    }

    public final String toString() {
        return this.f28423a;
    }
}
