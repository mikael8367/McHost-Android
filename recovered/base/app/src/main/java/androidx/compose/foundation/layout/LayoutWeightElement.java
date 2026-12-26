package androidx.compose.foundation.layout;

import s1.s0;
import x.o0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1133b;

    public LayoutWeightElement(float f10, boolean z2) {
        this.f1132a = f10;
        this.f1133b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f1132a == layoutWeightElement.f1132a && this.f1133b == layoutWeightElement.f1133b;
    }

    @Override // s1.s0
    public final n f() {
        o0 o0Var = new o0();
        o0Var.J = this.f1132a;
        o0Var.K = this.f1133b;
        return o0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(this.f1133b) + (Float.hashCode(this.f1132a) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        o0 o0Var = (o0) nVar;
        o0Var.J = this.f1132a;
        o0Var.K = this.f1133b;
    }
}
