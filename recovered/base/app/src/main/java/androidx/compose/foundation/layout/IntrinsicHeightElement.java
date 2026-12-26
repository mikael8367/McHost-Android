package androidx.compose.foundation.layout;

import s1.s0;
import t.f;
import x.l0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class IntrinsicHeightElement extends s0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicHeightElement ? (IntrinsicHeightElement) obj : null) != null;
    }

    @Override // s1.s0
    public final n f() {
        l0 l0Var = new l0();
        l0Var.J = 1;
        l0Var.K = true;
        return l0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(true) + (f.d(1) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        l0 l0Var = (l0) nVar;
        l0Var.J = 1;
        l0Var.K = true;
    }
}
