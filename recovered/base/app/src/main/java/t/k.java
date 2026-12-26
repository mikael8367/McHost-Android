package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32405b;

    public k(float f10, float f11) {
        this.f32404a = f10;
        this.f32405b = f11;
    }

    @Override // t.n
    public final float a(int i4) {
        if (i4 != 0) {
            return i4 != 1 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f32405b;
        }
        return this.f32404a;
    }

    @Override // t.n
    public final int b() {
        return 2;
    }

    @Override // t.n
    public final n c() {
        return new k(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t.n
    public final void d() {
        this.f32404a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32405b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.n
    public final void e(int i4, float f10) {
        if (i4 == 0) {
            this.f32404a = f10;
        } else {
            if (i4 != 1) {
                return;
            }
            this.f32405b = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f32404a == this.f32404a && kVar.f32405b == this.f32405b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32405b) + (Float.hashCode(this.f32404a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f32404a + ", v2 = " + this.f32405b;
    }
}
