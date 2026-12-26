package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11561a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d10) {
        if (d10 > 0.0d && s80.z(d10)) {
            long jH = s80.h(d10);
            if ((jH & ((-1) + jH)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public static int b(double d10) {
        boolean zA;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z2 = false;
        iz.u("x must be positive and finite", d10 > 0.0d && s80.z(d10));
        int exponent = Math.getExponent(d10);
        if (Math.getExponent(d10) < -1022) {
            return b(d10 * 4.503599627370496E15d) - 52;
        }
        switch (o81.f11228a[roundingMode.ordinal()]) {
            case 1:
                hf1.p(a(d10));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z2 = !a(d10);
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z2 = exponent < 0;
                zA = a(d10);
                z2 &= !zA;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z2 = exponent >= 0;
                zA = a(d10);
                z2 &= !zA;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z2 = true;
                }
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    public static boolean c(double d10) {
        if (s80.z(d10)) {
            return d10 == 0.0d || 52 - Long.numberOfTrailingZeros(s80.h(d10)) <= Math.getExponent(d10);
        }
        return false;
    }
}
