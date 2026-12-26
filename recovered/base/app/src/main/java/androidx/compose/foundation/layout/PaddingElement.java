package androidx.compose.foundation.layout;

import com.unity3d.services.UnityAdsConstants;
import m2.e;
import s.f0;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1140d;

    public PaddingElement(float f10, float f11, float f12, float f13) {
        this.f1137a = f10;
        this.f1138b = f11;
        this.f1139c = f12;
        this.f1140d = f13;
        if ((f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !e.a(f10, Float.NaN)) || ((f11 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !e.a(f11, Float.NaN)) || ((f12 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !e.a(f12, Float.NaN)) || (f13 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !e.a(f13, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f1137a, paddingElement.f1137a) && e.a(this.f1138b, paddingElement.f1138b) && e.a(this.f1139c, paddingElement.f1139c) && e.a(this.f1140d, paddingElement.f1140d);
    }

    @Override // s1.s0
    public final n f() {
        x.s0 s0Var = new x.s0();
        s0Var.J = this.f1137a;
        s0Var.K = this.f1138b;
        s0Var.L = this.f1139c;
        s0Var.M = this.f1140d;
        s0Var.N = true;
        return s0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(true) + f0.d(this.f1140d, f0.d(this.f1139c, f0.d(this.f1138b, Float.hashCode(this.f1137a) * 31, 31), 31), 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        x.s0 s0Var = (x.s0) nVar;
        s0Var.J = this.f1137a;
        s0Var.K = this.f1138b;
        s0Var.L = this.f1139c;
        s0Var.M = this.f1140d;
        s0Var.N = true;
    }
}
