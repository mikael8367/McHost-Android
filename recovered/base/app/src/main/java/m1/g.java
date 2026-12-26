package m1;

import cf.n5;
import cf.rc;
import m2.p;
import ug.c0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements r1.e, a {
    public a J;
    public d K;
    public final r1.i L;

    public g(a aVar, d dVar) {
        this.J = aVar;
        this.K = dVar == null ? new d() : dVar;
        r1.i iVar = new r1.i(i.f28091a);
        iVar.f31235f.setValue(this);
        this.L = iVar;
    }

    public final a A0() {
        if (this.I) {
            return (a) d(i.f28091a);
        }
        return null;
    }

    @Override // m1.a
    public final long K(int i4, long j) {
        long jK;
        a aVarA0 = A0();
        if (aVarA0 != null) {
            jK = aVarA0.K(i4, j);
        } else {
            int i10 = c1.c.f2939e;
            jK = c1.c.f2936b;
        }
        return c1.c.g(jK, this.J.K(i4, c1.c.f(j, jK)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // m1.a
    public final Object Q(long j, long j10, ag.c cVar) {
        e eVar;
        g gVar;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i4 = eVar.f28084f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eVar.f28084f = i4 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, (cg.c) cVar);
            }
        } else {
            eVar = new e(this, (cg.c) cVar);
        }
        e eVar2 = eVar;
        Object objQ = eVar2.f28082d;
        bg.a aVar = bg.a.f2840a;
        int i10 = eVar2.f28084f;
        if (i10 != 0) {
            if (i10 == 1) {
                j12 = eVar2.f28081c;
                j11 = eVar2.f28080b;
                gVar = eVar2.f28079a;
                n5.y(objQ);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j15 = eVar2.f28080b;
                n5.y(objQ);
            }
            j14 = ((p) objQ).f28128a;
            j13 = j15;
            return new p(p.e(j13, j14));
        }
        n5.y(objQ);
        a aVar2 = this.J;
        eVar2.f28079a = this;
        eVar2.f28080b = j;
        eVar2.f28081c = j10;
        eVar2.f28084f = 1;
        objQ = aVar2.Q(j, j10, eVar2);
        if (objQ != aVar) {
            gVar = this;
            j11 = j;
            j12 = j10;
        }
        return aVar;
        j13 = ((p) objQ).f28128a;
        a aVarA0 = gVar.A0();
        if (aVarA0 != null) {
            long jE = p.e(j11, j13);
            long jD = p.d(j12, j13);
            eVar2.f28079a = null;
            eVar2.f28080b = j13;
            eVar2.f28084f = 2;
            objQ = aVarA0.Q(jE, jD, eVar2);
            if (objQ != aVar) {
                j15 = j13;
                j14 = ((p) objQ).f28128a;
                j13 = j15;
            }
            return aVar;
        }
        j14 = p.f28126b;
        return new p(p.e(j13, j14));
    }

    @Override // r1.e
    public final rc R() {
        return this.L;
    }

    @Override // m1.a
    public final long c0(int i4, long j, long j10) {
        long jC0;
        long jC1 = this.J.c0(i4, j, j10);
        a aVarA0 = A0();
        if (aVarA0 != null) {
            jC0 = aVarA0.c0(i4, c1.c.g(j, jC1), c1.c.f(j10, jC1));
        } else {
            int i10 = c1.c.f2939e;
            jC0 = c1.c.f2936b;
        }
        return c1.c.g(jC1, jC0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r11 == r1) goto L27;
     */
    @Override // m1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(long r9, ag.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof m1.f
            if (r0 == 0) goto L13
            r0 = r11
            m1.f r0 = (m1.f) r0
            int r1 = r0.f28089e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f28089e = r1
            goto L1a
        L13:
            m1.f r0 = new m1.f
            cg.c r11 = (cg.c) r11
            r0.<init>(r8, r11)
        L1a:
            java.lang.Object r11 = r0.f28087c
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f28089e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r9 = r0.f28086b
            cf.n5.y(r11)
            goto L75
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            long r9 = r0.f28086b
            m1.g r2 = r0.f28085a
            cf.n5.y(r11)
            goto L55
        L3e:
            cf.n5.y(r11)
            m1.a r11 = r8.A0()
            if (r11 == 0) goto L5d
            r0.f28085a = r8
            r0.f28086b = r9
            r0.f28089e = r4
            java.lang.Object r11 = r11.r(r9, r0)
            if (r11 != r1) goto L54
            goto L74
        L54:
            r2 = r8
        L55:
            m2.p r11 = (m2.p) r11
            long r4 = r11.f28128a
        L59:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L61
        L5d:
            long r4 = m2.p.f28126b
            r2 = r8
            goto L59
        L61:
            m1.a r11 = r2.J
            long r4 = m2.p.d(r4, r9)
            r2 = 0
            r0.f28085a = r2
            r0.f28086b = r9
            r0.f28089e = r3
            java.lang.Object r11 = r11.r(r4, r0)
            if (r11 != r1) goto L75
        L74:
            return r1
        L75:
            m2.p r11 = (m2.p) r11
            long r0 = r11.f28128a
            long r9 = m2.p.e(r9, r0)
            m2.p r11 = new m2.p
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.g.r(long, ag.c):java.lang.Object");
    }

    @Override // x0.n
    public final void s0() {
        d dVar = this.K;
        dVar.f28076a = this;
        dVar.f28077b = new a2.a(this, 24);
        dVar.f28078c = o0();
    }

    @Override // x0.n
    public final void t0() {
        d dVar = this.K;
        if (dVar.f28076a == this) {
            dVar.f28076a = null;
        }
    }

    public final c0 z0() {
        g gVar = this.I ? (g) d(i.f28091a) : null;
        if (gVar != null) {
            return gVar.z0();
        }
        c0 c0Var = this.K.f28078c;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
