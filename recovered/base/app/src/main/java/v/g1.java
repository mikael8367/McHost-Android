package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 implements m1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o1 f33730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33731b;

    public g1(o1 o1Var, boolean z2) {
        this.f33730a = o1Var;
        this.f33731b = z2;
    }

    @Override // m1.a
    public final long K(int i4, long j) {
        if (i4 == 2) {
            this.f33730a.f33792g.setValue(Boolean.TRUE);
        }
        return c1.c.f2936b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // m1.a
    public final Object Q(long j, long j10, ag.c cVar) {
        f1 f1Var;
        long jD;
        g1 g1Var;
        if (cVar instanceof f1) {
            f1Var = (f1) cVar;
            int i4 = f1Var.f33718e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                f1Var.f33718e = i4 - Integer.MIN_VALUE;
            } else {
                f1Var = new f1(this, (cg.c) cVar);
            }
        } else {
            f1Var = new f1(this, (cg.c) cVar);
        }
        Object objB = f1Var.f33716c;
        bg.a aVar = bg.a.f2840a;
        int i10 = f1Var.f33718e;
        if (i10 == 0) {
            n5.y(objB);
            if (this.f33731b) {
                f1Var.f33714a = this;
                f1Var.f33715b = j10;
                f1Var.f33718e = 1;
                objB = this.f33730a.b(j10, f1Var);
                if (objB == aVar) {
                    return aVar;
                }
                g1Var = this;
            } else {
                jD = m2.p.f28126b;
                g1Var = this;
            }
            m2.p pVar = new m2.p(jD);
            g1Var.f33730a.f33792g.setValue(Boolean.FALSE);
            return pVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j10 = f1Var.f33715b;
        g1Var = f1Var.f33714a;
        n5.y(objB);
        jD = m2.p.d(j10, ((m2.p) objB).f28128a);
        m2.p pVar2 = new m2.p(jD);
        g1Var.f33730a.f33792g.setValue(Boolean.FALSE);
        return pVar2;
    }

    @Override // m1.a
    public final long c0(int i4, long j, long j10) {
        if (!this.f33731b) {
            return c1.c.f2936b;
        }
        o1 o1Var = this.f33730a;
        if (o1Var.f33786a.a()) {
            return c1.c.f2936b;
        }
        i1 i1Var = o1Var.f33786a;
        float fD = o1Var.f33787b == r0.f33812b ? c1.c.d(j10) : c1.c.e(j10);
        if (o1Var.f33789d) {
            fD *= -1;
        }
        float fD2 = i1Var.d(fD);
        if (o1Var.f33789d) {
            fD2 *= -1;
        }
        return o1Var.d(fD2);
    }
}
