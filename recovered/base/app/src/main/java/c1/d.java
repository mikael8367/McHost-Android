package c1;

import cf.sj;
import com.unity3d.services.UnityAdsConstants;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f2941e = new d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2945d;

    public d(float f10, float f11, float f12, float f13) {
        this.f2942a = f10;
        this.f2943b = f11;
        this.f2944c = f12;
        this.f2945d = f13;
    }

    public static d a(d dVar, float f10, float f11, float f12, int i4) {
        if ((i4 & 1) != 0) {
            f10 = dVar.f2942a;
        }
        float f13 = dVar.f2943b;
        if ((i4 & 4) != 0) {
            f11 = dVar.f2944c;
        }
        if ((i4 & 8) != 0) {
            f12 = dVar.f2945d;
        }
        return new d(f10, f13, f11, f12);
    }

    public final long b() {
        return d9.a.a((d() / 2.0f) + this.f2942a, (c() / 2.0f) + this.f2943b);
    }

    public final float c() {
        return this.f2945d - this.f2943b;
    }

    public final float d() {
        return this.f2944c - this.f2942a;
    }

    public final d e(d dVar) {
        return new d(Math.max(this.f2942a, dVar.f2942a), Math.max(this.f2943b, dVar.f2943b), Math.min(this.f2944c, dVar.f2944c), Math.min(this.f2945d, dVar.f2945d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f2942a, dVar.f2942a) == 0 && Float.compare(this.f2943b, dVar.f2943b) == 0 && Float.compare(this.f2944c, dVar.f2944c) == 0 && Float.compare(this.f2945d, dVar.f2945d) == 0;
    }

    public final d f(float f10, float f11) {
        return new d(this.f2942a + f10, this.f2943b + f11, this.f2944c + f10, this.f2945d + f11);
    }

    public final d g(long j) {
        return new d(c.d(j) + this.f2942a, c.e(j) + this.f2943b, c.d(j) + this.f2944c, c.e(j) + this.f2945d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f2945d) + f0.d(this.f2944c, f0.d(this.f2943b, Float.hashCode(this.f2942a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + sj.v(this.f2942a) + ", " + sj.v(this.f2943b) + ", " + sj.v(this.f2944c) + ", " + sj.v(this.f2945d) + ')';
    }
}
