package androidx.compose.ui.layout;

import kg.c;
import kotlin.jvm.internal.n;
import q1.m0;
import s1.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1206a;

    /* JADX WARN: Multi-variable type inference failed */
    public OnGloballyPositionedElement(c cVar) {
        this.f1206a = (n) cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnGloballyPositionedElement)) {
            return false;
        }
        return this.f1206a.equals(((OnGloballyPositionedElement) obj).f1206a);
    }

    @Override // s1.s0
    public final x0.n f() {
        m0 m0Var = new m0();
        m0Var.J = this.f1206a;
        return m0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1206a.hashCode();
    }

    @Override // s1.s0
    public final void m(x0.n nVar) {
        ((m0) nVar).J = this.f1206a;
    }
}
