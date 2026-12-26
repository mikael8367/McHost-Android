package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32396a;

    public j(float f10) {
        this.f32396a = f10;
    }

    @Override // t.n
    public final float a(int i4) {
        return i4 == 0 ? this.f32396a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.n
    public final int b() {
        return 1;
    }

    @Override // t.n
    public final n c() {
        return new j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t.n
    public final void d() {
        this.f32396a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.n
    public final void e(int i4, float f10) {
        if (i4 == 0) {
            this.f32396a = f10;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j) && ((j) obj).f32396a == this.f32396a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32396a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f32396a;
    }
}
