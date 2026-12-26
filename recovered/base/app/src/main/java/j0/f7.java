package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f7 implements f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.f f24131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24132b;

    public f7(x0.f fVar, int i4) {
        this.f24131a = fVar;
        this.f24132b = i4;
    }

    @Override // j0.f3
    public final int a(m2.j jVar, long j, int i4) {
        int i10 = (int) (j & 4294967295L);
        int i11 = this.f24132b;
        if (i4 < i10 - (i11 * 2)) {
            return cf.l3.n(this.f24131a.a(i4, i10), i11, (i10 - i11) - i4);
        }
        return s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i10 - i4) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7)) {
            return false;
        }
        f7 f7Var = (f7) obj;
        return this.f24131a.equals(f7Var.f24131a) && this.f24132b == f7Var.f24132b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24132b) + (Float.hashCode(this.f24131a.f35292a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f24131a);
        sb2.append(", margin=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f24132b, ')');
    }
}
