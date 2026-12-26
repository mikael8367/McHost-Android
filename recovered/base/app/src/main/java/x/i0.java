package x;

import j0.g3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements q1.t, r1.c, r1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f35180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f35181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f35182c;

    public i0(h1 h1Var) {
        this.f35180a = h1Var;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f35181b = l0.p.M(h1Var, o0Var);
        this.f35182c = l0.p.M(h1Var, o0Var);
    }

    @Override // q1.t
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        l0.a1 a1Var = this.f35181b;
        int iA = ((h1) a1Var.getValue()).a(j0Var, j0Var.getLayoutDirection());
        int iD = ((h1) a1Var.getValue()).d(j0Var);
        int iB = ((h1) a1Var.getValue()).b(j0Var, j0Var.getLayoutDirection()) + iA;
        int iC = ((h1) a1Var.getValue()).c(j0Var) + iD;
        q1.q0 q0VarB = g0Var.B(cf.v.G(-iB, j, -iC));
        return j0Var.E(cf.v.n(q0VarB.f30208a + iB, j), cf.v.m(q0VarB.f30209b + iC, j), wf.u.f35061a, new g3(q0VarB, iA, iD, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            return kotlin.jvm.internal.m.a(((i0) obj).f35180a, this.f35180a);
        }
        return false;
    }

    @Override // r1.f
    public final r1.h getKey() {
        return l1.f35219a;
    }

    @Override // r1.f
    public final Object getValue() {
        return (h1) this.f35182c.getValue();
    }

    public final int hashCode() {
        return this.f35180a.hashCode();
    }

    @Override // r1.c
    public final void l(r1.g gVar) {
        h1 h1Var = (h1) gVar.d(l1.f35219a);
        h1 h1Var2 = this.f35180a;
        this.f35181b.setValue(new y(h1Var2, h1Var));
        this.f35182c.setValue(new d1(h1Var, h1Var2));
    }
}
