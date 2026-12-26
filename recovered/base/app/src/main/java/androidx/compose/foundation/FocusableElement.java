package androidx.compose.foundation;

import kotlin.jvm.internal.m;
import s1.s0;
import u.b0;
import u.c0;
import w.d;
import w.e;
import w.k;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1100a;

    public FocusableElement(k kVar) {
        this.f1100a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return m.a(this.f1100a, ((FocusableElement) obj).f1100a);
        }
        return false;
    }

    @Override // s1.s0
    public final n f() {
        return new c0(this.f1100a);
    }

    @Override // s1.s0
    public final int hashCode() {
        k kVar = this.f1100a;
        if (kVar != null) {
            return kVar.hashCode();
        }
        return 0;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        d dVar;
        b0 b0Var = ((c0) nVar).N;
        k kVar = b0Var.J;
        k kVar2 = this.f1100a;
        if (m.a(kVar, kVar2)) {
            return;
        }
        k kVar3 = b0Var.J;
        if (kVar3 != null && (dVar = b0Var.K) != null) {
            kVar3.b(new e(dVar));
        }
        b0Var.K = null;
        b0Var.J = kVar2;
    }
}
