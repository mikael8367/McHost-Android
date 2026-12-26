package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32411c;

    public l(float f10, float f11, float f12) {
        this.f32409a = f10;
        this.f32410b = f11;
        this.f32411c = f12;
    }

    @Override // t.n
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f32409a;
        }
        if (i4 != 1) {
            return i4 != 2 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f32411c;
        }
        return this.f32410b;
    }

    @Override // t.n
    public final int b() {
        return 3;
    }

    @Override // t.n
    public final n c() {
        return new l(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t.n
    public final void d() {
        this.f32409a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32410b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f32411c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.n
    public final void e(int i4, float f10) {
        if (i4 == 0) {
            this.f32409a = f10;
        } else if (i4 == 1) {
            this.f32410b = f10;
        } else {
            if (i4 != 2) {
                return;
            }
            this.f32411c = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f32409a == this.f32409a && lVar.f32410b == this.f32410b && lVar.f32411c == this.f32411c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32411c) + s.f0.d(this.f32410b, Float.hashCode(this.f32409a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f32409a + ", v2 = " + this.f32410b + ", v3 = " + this.f32411c;
    }
}
