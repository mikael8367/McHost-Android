package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e7 implements e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.d f24092a;

    public e7(x0.d dVar) {
        this.f24092a = dVar;
    }

    @Override // j0.e3
    public final int a(m2.j jVar, long j, int i4, m2.l lVar) {
        int i10 = (int) (j >> 32);
        if (i4 < i10) {
            return cf.l3.n(this.f24092a.a(i4, i10, lVar), 0, i10 - i4);
        }
        float f10 = (i10 - i4) / 2.0f;
        m2.l lVar2 = m2.l.f28118a;
        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (lVar != lVar2) {
            f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * (-1);
        }
        return s.f0.c(1, f11, f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e7) && this.f24092a.equals(((e7) obj).f24092a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f24092a.f35290a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f24092a + ", margin=0)";
    }
}
