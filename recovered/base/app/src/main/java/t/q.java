package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32444b;

    public q(float f10, float f11) {
        this.f32443a = f10;
        this.f32444b = f11;
        if (Float.isNaN(f10) || Float.isNaN(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) || Float.isNaN(f11) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", 0.0, " + f11 + ", 1.0.").toString());
        }
    }

    public static float b(float f10, float f11, float f12) {
        float f13 = 3;
        float f14 = 1 - f12;
        return (f12 * f12 * f12) + (f13 * f11 * f14 * f12 * f12) + (f10 * f13 * f14 * f14 * f12);
    }

    @Override // t.t
    public final float a(float f10) {
        if (f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f10 >= 1.0f) {
            return f10;
        }
        float f11 = 0.0f;
        float f12 = 1.0f;
        while (true) {
            float f13 = (f11 + f12) / 2;
            float fB = b(this.f32443a, this.f32444b, f13);
            if (Math.abs(f10 - fB) < 0.001f) {
                return b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, f13);
            }
            if (fB < f10) {
                f11 = f13;
            } else {
                f12 = f13;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f32443a == qVar.f32443a && this.f32444b == qVar.f32444b;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + s.f0.d(this.f32444b, s.f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.hashCode(this.f32443a) * 31, 31), 31);
    }
}
