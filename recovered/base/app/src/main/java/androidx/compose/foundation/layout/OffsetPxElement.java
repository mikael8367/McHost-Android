package androidx.compose.foundation.layout;

import kotlin.jvm.internal.m;
import s1.s0;
import x.r0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class OffsetPxElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f1136a;

    public OffsetPxElement(kg.c cVar) {
        this.f1136a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && m.a(this.f1136a, offsetPxElement.f1136a);
    }

    @Override // s1.s0
    public final n f() {
        r0 r0Var = new r0();
        r0Var.J = this.f1136a;
        r0Var.K = true;
        return r0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f1136a.hashCode() * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        r0 r0Var = (r0) nVar;
        r0Var.J = this.f1136a;
        r0Var.K = true;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f1136a + ", rtlAware=true)";
    }
}
