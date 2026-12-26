package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32421d;

    public m(float f10, float f11, float f12, float f13) {
        this.f32418a = f10;
        this.f32419b = f11;
        this.f32420c = f12;
        this.f32421d = f13;
    }

    @Override // t.n
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f32418a;
        }
        if (i4 == 1) {
            return this.f32419b;
        }
        if (i4 != 2) {
            return i4 != 3 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f32421d;
        }
        return this.f32420c;
    }

    @Override // t.n
    public final int b() {
        return 4;
    }

    @Override // t.n
    public final n c() {
        return new m(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t.n
    public final void d() {
        this.f32418a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32419b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32420c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32421d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.n
    public final void e(int i4, float f10) {
        if (i4 == 0) {
            this.f32418a = f10;
            return;
        }
        if (i4 == 1) {
            this.f32419b = f10;
        } else if (i4 == 2) {
            this.f32420c = f10;
        } else {
            if (i4 != 3) {
                return;
            }
            this.f32421d = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.f32418a == this.f32418a && mVar.f32419b == this.f32419b && mVar.f32420c == this.f32420c && mVar.f32421d == this.f32421d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32421d) + s.f0.d(this.f32420c, s.f0.d(this.f32419b, Float.hashCode(this.f32418a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f32418a + ", v2 = " + this.f32419b + ", v3 = " + this.f32420c + ", v4 = " + this.f32421d;
    }
}
