package u;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends x0.n implements s1.f1 {
    public w.k J;
    public w.h K;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A0(cg.c cVar) {
        l0 l0Var;
        n0 n0Var;
        if (cVar instanceof l0) {
            l0Var = (l0) cVar;
            int i4 = l0Var.f33124d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l0Var.f33124d = i4 - Integer.MIN_VALUE;
            } else {
                l0Var = new l0(this, cVar);
            }
        } else {
            l0Var = new l0(this, cVar);
        }
        Object obj = l0Var.f33122b;
        bg.a aVar = bg.a.f2840a;
        int i10 = l0Var.f33124d;
        if (i10 == 0) {
            n5.y(obj);
            w.h hVar = this.K;
            if (hVar != null) {
                w.i iVar = new w.i(hVar);
                w.k kVar = this.J;
                l0Var.f33121a = this;
                l0Var.f33124d = 1;
                if (kVar.a(iVar, l0Var) == aVar) {
                    return aVar;
                }
                n0Var = this;
            }
            return vf.r.f34459a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n0Var = l0Var.f33121a;
        n5.y(obj);
        n0Var.K = null;
        return vf.r.f34459a;
    }

    public final void B0() {
        w.h hVar = this.K;
        if (hVar != null) {
            this.J.b(new w.i(hVar));
            this.K = null;
        }
    }

    @Override // s1.f1
    public final void F() {
        B0();
    }

    @Override // s1.f1
    public final void X(n1.h hVar, n1.i iVar, long j) {
        if (iVar == n1.i.f28310b) {
            int i4 = hVar.f28308d;
            ag.c cVar = null;
            if (i4 == 4) {
                ug.e0.D(o0(), null, null, new m0(this, cVar, 0), 3);
            } else if (i4 == 5) {
                ug.e0.D(o0(), null, null, new m0(this, cVar, 1), 3);
            }
        }
    }

    @Override // x0.n
    public final void t0() {
        B0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z0(cg.c cVar) {
        k0 k0Var;
        n0 n0Var;
        w.h hVar;
        if (cVar instanceof k0) {
            k0Var = (k0) cVar;
            int i4 = k0Var.f33109e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k0Var.f33109e = i4 - Integer.MIN_VALUE;
            } else {
                k0Var = new k0(this, cVar);
            }
        } else {
            k0Var = new k0(this, cVar);
        }
        Object obj = k0Var.f33107c;
        bg.a aVar = bg.a.f2840a;
        int i10 = k0Var.f33109e;
        if (i10 == 0) {
            n5.y(obj);
            if (this.K == null) {
                w.h hVar2 = new w.h();
                w.k kVar = this.J;
                k0Var.f33105a = this;
                k0Var.f33106b = hVar2;
                k0Var.f33109e = 1;
                if (kVar.a(hVar2, k0Var) == aVar) {
                    return aVar;
                }
                n0Var = this;
                hVar = hVar2;
            }
            return vf.r.f34459a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hVar = k0Var.f33106b;
        n0Var = k0Var.f33105a;
        n5.y(obj);
        n0Var.K = hVar;
        return vf.r.f34459a;
    }
}
