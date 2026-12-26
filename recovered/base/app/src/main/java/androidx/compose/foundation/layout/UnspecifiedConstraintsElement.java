package androidx.compose.foundation.layout;

import m2.e;
import s1.s0;
import x.f1;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1148b;

    public UnspecifiedConstraintsElement(float f10, float f11) {
        this.f1147a = f10;
        this.f1148b = f11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f1147a, unspecifiedConstraintsElement.f1147a) && e.a(this.f1148b, unspecifiedConstraintsElement.f1148b);
    }

    @Override // s1.s0
    public final n f() {
        f1 f1Var = new f1();
        f1Var.J = this.f1147a;
        f1Var.K = this.f1148b;
        return f1Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Float.hashCode(this.f1148b) + (Float.hashCode(this.f1147a) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        f1 f1Var = (f1) nVar;
        f1Var.J = this.f1147a;
        f1Var.K = this.f1148b;
    }
}
