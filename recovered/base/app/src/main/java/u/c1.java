package u;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x.u0 f33057b;

    public c1() {
        long jD = d1.h0.d(4284900966L);
        x.u0 u0VarA = androidx.compose.foundation.layout.a.a(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f33056a = jD;
        this.f33057b = u0VarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        c1 c1Var = (c1) obj;
        return d1.u.d(this.f33056a, c1Var.f33056a) && kotlin.jvm.internal.m.a(this.f33057b, c1Var.f33057b);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return this.f33057b.hashCode() + (Long.hashCode(this.f33056a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        s.f0.w(this.f33056a, ", drawPadding=", sb2);
        sb2.append(this.f33057b);
        sb2.append(')');
        return sb2.toString();
    }
}
