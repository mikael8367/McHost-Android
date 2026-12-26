package x;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f35279a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35280b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f35281c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Float.compare(this.f35279a, z0Var.f35279a) == 0 && this.f35280b == z0Var.f35280b && kotlin.jvm.internal.m.a(this.f35281c, z0Var.f35281c);
    }

    public final int hashCode() {
        int iF = s.f0.f(Float.hashCode(this.f35279a) * 31, 31, this.f35280b);
        v vVar = this.f35281c;
        return iF + (vVar == null ? 0 : vVar.E.hashCode());
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f35279a + ", fill=" + this.f35280b + ", crossAxisAlignment=" + this.f35281c + ')';
    }
}
