package androidx.compose.foundation.layout;

import m2.e;
import s.f0;
import s1.s0;
import x.q0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1135b;

    public OffsetElement(float f10, float f11) {
        this.f1134a = f10;
        this.f1135b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        return offsetElement != null && e.a(this.f1134a, offsetElement.f1134a) && e.a(this.f1135b, offsetElement.f1135b);
    }

    @Override // s1.s0
    public final n f() {
        q0 q0Var = new q0();
        q0Var.J = this.f1134a;
        q0Var.K = this.f1135b;
        q0Var.L = true;
        return q0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(true) + f0.d(this.f1135b, Float.hashCode(this.f1134a) * 31, 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        q0 q0Var = (q0) nVar;
        q0Var.J = this.f1134a;
        q0Var.K = this.f1135b;
        q0Var.L = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) e.b(this.f1134a)) + ", y=" + ((Object) e.b(this.f1135b)) + ", rtlAware=true)";
    }
}
