package of;

import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import d1.m0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f28698c;

    public g0(float f10, float f11, int i4, int i10) {
        f10 = (i10 & 1) != 0 ? 3 : f10;
        f11 = (i10 & 4) != 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f11;
        this.f28696a = f10;
        this.f28697b = i4;
        this.f28698c = f11;
    }

    @Override // d1.m0
    public final d1.h0 e(long j, m2.l layoutDirection, m2.b density) {
        float fW;
        kotlin.jvm.internal.m.f(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.m.f(density, "density");
        float f10 = this.f28698c;
        int i4 = this.f28697b;
        int i10 = 1;
        if (f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            fW = (c1.f.c(j) * f10) / (i4 < 1 ? 1 : i4);
        } else {
            fW = density.W(this.f28696a);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i4 != 0 && fW > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f11 = i4 * fW;
            if (2 * f11 <= c1.f.c(j)) {
                float fD = c1.f.d(j);
                float fB = c1.f.b(j);
                d1.i iVarH = d1.h0.h();
                Path path = iVarH.f19316a;
                path.moveTo(f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                iVarH.c(fD - f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (1 <= i4) {
                    int i11 = 1;
                    while (true) {
                        int i12 = i4 - i11;
                        float f12 = i11 * fW;
                        iVarH.c(fD - ((i12 + 1) * fW), f12);
                        iVarH.c(fD - (i12 * fW), f12);
                        if (i11 == i4) {
                            break;
                        }
                        i11++;
                    }
                }
                iVarH.c(fD, fB - f11);
                if (1 <= i4) {
                    int i13 = 1;
                    while (true) {
                        float f13 = fD - (i13 * fW);
                        int i14 = i4 - i13;
                        iVarH.c(f13, fB - ((i14 + 1) * fW));
                        iVarH.c(f13, fB - (i14 * fW));
                        if (i13 == i4) {
                            break;
                        }
                        i13++;
                    }
                }
                iVarH.c(f11, fB);
                if (1 <= i4) {
                    int i15 = 1;
                    while (true) {
                        int i16 = i4 - i15;
                        float f14 = fB - (i15 * fW);
                        iVarH.c((i16 + 1) * fW, f14);
                        iVarH.c(i16 * fW, f14);
                        if (i15 == i4) {
                            break;
                        }
                        i15++;
                    }
                }
                iVarH.c(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11);
                if (1 <= i4) {
                    while (true) {
                        float f15 = i10 * fW;
                        int i17 = i4 - i10;
                        iVarH.c(f15, (i17 + 1) * fW);
                        iVarH.c(f15, i17 * fW);
                        if (i10 == i4) {
                            break;
                        }
                        i10++;
                    }
                }
                path.close();
                return new d1.d0(iVarH);
            }
        }
        return new d1.e0(new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.f.d(j), c1.f.b(j)));
    }
}
