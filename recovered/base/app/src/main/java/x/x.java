package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends t1.f0 implements q1.t, r1.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f35261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.internal.n f35262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.a1 f35263e;

    /* JADX WARN: Multi-variable type inference failed */
    public x(h1 h1Var, kg.e eVar) {
        this.f35261c = h1Var;
        this.f35262d = (kotlin.jvm.internal.n) eVar;
        this.f35263e = l0.p.M(h1Var, l0.o0.f26392e);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kg.e, kotlin.jvm.internal.n] */
    @Override // q1.t
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        int iIntValue = ((Number) this.f35262d.invoke((h1) this.f35263e.getValue(), j0Var)).intValue();
        wf.u uVar = wf.u.f35061a;
        if (iIntValue == 0) {
            return j0Var.E(0, 0, uVar, l.f35215d);
        }
        q1.q0 q0VarB = g0Var.B(m2.a.a(j, 0, 0, iIntValue, iIntValue, 3));
        return j0Var.E(q0VarB.f30208a, iIntValue, uVar, new a1.h(q0VarB, 11));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.m.a(this.f35261c, xVar.f35261c) && this.f35262d.equals(xVar.f35262d);
    }

    public final int hashCode() {
        return this.f35262d.hashCode() + (this.f35261c.hashCode() * 31);
    }

    @Override // r1.c
    public final void l(r1.g gVar) {
        this.f35263e.setValue(new y(this.f35261c, (h1) gVar.d(l1.f35219a)));
    }
}
