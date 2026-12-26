package d1;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f19329d = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19332c;

    public l0(float f10, long j, long j10) {
        this.f19330a = j;
        this.f19331b = j10;
        this.f19332c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return u.d(this.f19330a, l0Var.f19330a) && c1.c.b(this.f19331b, l0Var.f19331b) && this.f19332c == l0Var.f19332c;
    }

    public final int hashCode() {
        int i4 = u.f19350h;
        int iHashCode = Long.hashCode(this.f19330a) * 31;
        int i10 = c1.c.f2939e;
        return Float.hashCode(this.f19332c) + s.f0.g(iHashCode, this.f19331b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        s.f0.w(this.f19330a, ", offset=", sb2);
        sb2.append((Object) c1.c.i(this.f19331b));
        sb2.append(", blurRadius=");
        return l.c.k(sb2, this.f19332c, ')');
    }

    public l0() {
        this(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, h0.d(4278190080L), c1.c.f2936b);
    }
}
