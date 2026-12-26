package androidx.compose.foundation;

import kotlin.jvm.internal.m;
import s1.s0;
import u.n0;
import w.k;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class HoverableElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1101a;

    public HoverableElement(k kVar) {
        this.f1101a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && m.a(((HoverableElement) obj).f1101a, this.f1101a);
    }

    @Override // s1.s0
    public final n f() {
        n0 n0Var = new n0();
        n0Var.J = this.f1101a;
        return n0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1101a.hashCode() * 31;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        n0 n0Var = (n0) nVar;
        k kVar = n0Var.J;
        k kVar2 = this.f1101a;
        if (m.a(kVar, kVar2)) {
            return;
        }
        n0Var.B0();
        n0Var.J = kVar2;
    }
}
