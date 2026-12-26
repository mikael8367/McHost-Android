package e1;

import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i4, int i10, long j, String str) {
        super(str, j, i4);
        this.f20475d = i10;
    }

    public static float g(float f10) {
        return l3.m(f10, -2.0f, 2.0f);
    }

    @Override // e1.c
    public final float a(int i4) {
        switch (this.f20475d) {
            case 0:
                return i4 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // e1.c
    public final float b(int i4) {
        switch (this.f20475d) {
            case 0:
                if (i4 == 0) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // e1.c
    public final long d(float f10, float f11, float f12) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        switch (this.f20475d) {
            case 0:
                float fM = (l3.m(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f) + 16.0f) / 116.0f;
                float fM2 = (l3.m(f11, -128.0f, 128.0f) * 0.002f) + fM;
                float f13 = fM2 > 0.20689656f ? fM2 * fM2 * fM2 : (fM2 - 0.13793103f) * 0.12841855f;
                float f14 = fM > 0.20689656f ? fM * fM * fM : (fM - 0.13793103f) * 0.12841855f;
                float[] fArr = i.f20474e;
                float f15 = f13 * fArr[0];
                float f16 = f14 * fArr[1];
                jFloatToRawIntBits = Float.floatToRawIntBits(f15);
                iFloatToRawIntBits = Float.floatToRawIntBits(f16);
                break;
            default:
                float fG = g(f10);
                float fG2 = g(f11);
                jFloatToRawIntBits = Float.floatToRawIntBits(fG);
                iFloatToRawIntBits = Float.floatToRawIntBits(fG2);
                break;
        }
        return (((long) iFloatToRawIntBits) & 4294967295L) | (jFloatToRawIntBits << 32);
    }

    @Override // e1.c
    public final float e(float f10, float f11, float f12) {
        switch (this.f20475d) {
            case 0:
                float fM = ((l3.m(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f) + 16.0f) / 116.0f) - (l3.m(f12, -128.0f, 128.0f) * 0.005f);
                return (fM > 0.20689656f ? fM * fM * fM : 0.12841855f * (fM - 0.13793103f)) * i.f20474e[2];
            default:
                return g(f12);
        }
    }

    @Override // e1.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        switch (this.f20475d) {
            case 0:
                float[] fArr = i.f20474e;
                float f14 = f10 / fArr[0];
                float f15 = f11 / fArr[1];
                float f16 = f12 / fArr[2];
                float fPow = f14 > 0.008856452f ? (float) Math.pow(f14, 0.33333334f) : (f14 * 7.787037f) + 0.13793103f;
                float fPow2 = f15 > 0.008856452f ? (float) Math.pow(f15, 0.33333334f) : (f15 * 7.787037f) + 0.13793103f;
                return h0.b(l3.m((116.0f * fPow2) - 16.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f), l3.m((fPow - fPow2) * 500.0f, -128.0f, 128.0f), l3.m((fPow2 - (f16 > 0.008856452f ? (float) Math.pow(f16, 0.33333334f) : (f16 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f13, cVar);
            default:
                return h0.b(g(f10), g(f11), g(f12), f13, cVar);
        }
    }
}
