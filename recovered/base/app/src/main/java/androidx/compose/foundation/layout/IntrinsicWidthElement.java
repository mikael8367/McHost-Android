package androidx.compose.foundation.layout;

import s1.s0;
import t.f;
import x.n0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends s0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null) != null;
    }

    @Override // s1.s0
    public final n f() {
        n0 n0Var = new n0();
        n0Var.J = 2;
        n0Var.K = true;
        return n0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(true) + (f.d(2) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        n0 n0Var = (n0) nVar;
        n0Var.J = 2;
        n0Var.K = true;
    }
}
