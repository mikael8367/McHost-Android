package androidx.compose.foundation.layout;

import s1.s0;
import x.g0;
import x0.e;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class HorizontalAlignElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1131a;

    public HorizontalAlignElement(e eVar) {
        this.f1131a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return this.f1131a.equals(horizontalAlignElement.f1131a);
    }

    @Override // s1.s0
    public final n f() {
        g0 g0Var = new g0();
        g0Var.J = this.f1131a;
        return g0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Float.hashCode(this.f1131a.f35291a);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((g0) nVar).J = this.f1131a;
    }
}
