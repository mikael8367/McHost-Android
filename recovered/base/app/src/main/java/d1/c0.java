package d1;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f19294a;

    public static float[] a() {
        return new float[]{1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
    }

    public static final long b(float[] fArr, long j) {
        float fD = c1.c.d(j);
        float fE = c1.c.e(j);
        float f10 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return d9.a.a(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f10, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f10);
    }

    public static final void c(float[] fArr, c1.b bVar) {
        long jB = b(fArr, d9.a.a(bVar.f2932a, bVar.f2933b));
        long jB2 = b(fArr, d9.a.a(bVar.f2932a, bVar.f2935d));
        long jB3 = b(fArr, d9.a.a(bVar.f2934c, bVar.f2933b));
        long jB4 = b(fArr, d9.a.a(bVar.f2934c, bVar.f2935d));
        bVar.f2932a = Math.min(Math.min(c1.c.d(jB), c1.c.d(jB2)), Math.min(c1.c.d(jB3), c1.c.d(jB4)));
        bVar.f2933b = Math.min(Math.min(c1.c.e(jB), c1.c.e(jB2)), Math.min(c1.c.e(jB3), c1.c.e(jB4)));
        bVar.f2934c = Math.max(Math.max(c1.c.d(jB), c1.c.d(jB2)), Math.max(c1.c.d(jB3), c1.c.d(jB4)));
        bVar.f2935d = Math.max(Math.max(c1.c.e(jB), c1.c.e(jB2)), Math.max(c1.c.e(jB3), c1.c.e(jB4)));
    }

    public static final void d(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                fArr[(i10 * 4) + i4] = i4 == i10 ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                i10++;
            }
            i4++;
        }
    }

    public static final void e(float[] fArr, float[] fArr2) {
        float fJ = h0.j(fArr, 0, fArr2, 0);
        float fJ2 = h0.j(fArr, 0, fArr2, 1);
        float fJ3 = h0.j(fArr, 0, fArr2, 2);
        float fJ4 = h0.j(fArr, 0, fArr2, 3);
        float fJ5 = h0.j(fArr, 1, fArr2, 0);
        float fJ6 = h0.j(fArr, 1, fArr2, 1);
        float fJ7 = h0.j(fArr, 1, fArr2, 2);
        float fJ8 = h0.j(fArr, 1, fArr2, 3);
        float fJ9 = h0.j(fArr, 2, fArr2, 0);
        float fJ10 = h0.j(fArr, 2, fArr2, 1);
        float fJ11 = h0.j(fArr, 2, fArr2, 2);
        float fJ12 = h0.j(fArr, 2, fArr2, 3);
        float fJ13 = h0.j(fArr, 3, fArr2, 0);
        float fJ14 = h0.j(fArr, 3, fArr2, 1);
        float fJ15 = h0.j(fArr, 3, fArr2, 2);
        float fJ16 = h0.j(fArr, 3, fArr2, 3);
        fArr[0] = fJ;
        fArr[1] = fJ2;
        fArr[2] = fJ3;
        fArr[3] = fJ4;
        fArr[4] = fJ5;
        fArr[5] = fJ6;
        fArr[6] = fJ7;
        fArr[7] = fJ8;
        fArr[8] = fJ9;
        fArr[9] = fJ10;
        fArr[10] = fJ11;
        fArr[11] = fJ12;
        fArr[12] = fJ13;
        fArr[13] = fJ14;
        fArr[14] = fJ15;
        fArr[15] = fJ16;
    }

    public static void f(float[] fArr, float f10, float f11) {
        float f12 = (fArr[8] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[4] * f11) + (fArr[0] * f10) + fArr[12];
        float f13 = (fArr[9] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[5] * f11) + (fArr[1] * f10) + fArr[13];
        float f14 = (fArr[10] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[6] * f11) + (fArr[2] * f10) + fArr[14];
        float f15 = (fArr[11] * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + (fArr[7] * f11) + (fArr[3] * f10) + fArr[15];
        fArr[12] = f12;
        fArr[13] = f13;
        fArr[14] = f14;
        fArr[15] = f15;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            return kotlin.jvm.internal.m.a(this.f19294a, ((c0) obj).f19294a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19294a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |");
        float[] fArr = this.f19294a;
        sb2.append(fArr[0]);
        sb2.append(' ');
        sb2.append(fArr[1]);
        sb2.append(' ');
        sb2.append(fArr[2]);
        sb2.append(' ');
        sb2.append(fArr[3]);
        sb2.append("|\n            |");
        sb2.append(fArr[4]);
        sb2.append(' ');
        sb2.append(fArr[5]);
        sb2.append(' ');
        sb2.append(fArr[6]);
        sb2.append(' ');
        sb2.append(fArr[7]);
        sb2.append("|\n            |");
        sb2.append(fArr[8]);
        sb2.append(' ');
        sb2.append(fArr[9]);
        sb2.append(' ');
        sb2.append(fArr[10]);
        sb2.append(' ');
        sb2.append(fArr[11]);
        sb2.append("|\n            |");
        sb2.append(fArr[12]);
        sb2.append(' ');
        sb2.append(fArr[13]);
        sb2.append(' ');
        sb2.append(fArr[14]);
        sb2.append(' ');
        sb2.append(fArr[15]);
        sb2.append("|\n        ");
        return sg.l.I(sb2.toString());
    }
}
