package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends q1.q0 implements q1.g0, a {
    public boolean F;
    public boolean G;
    public boolean H;
    public m2.a I;
    public boolean K;
    public boolean O;
    public Object Q;
    public boolean R;
    public final /* synthetic */ m0 S;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31849f;
    public int C = Integer.MAX_VALUE;
    public int D = Integer.MAX_VALUE;
    public int E = 3;
    public long J = m2.i.f28110b;
    public final g0 L = new g0(this, 1);
    public final n0.f M = new n0.f(new j0[16]);
    public boolean N = true;
    public boolean P = true;

    public j0(m0 m0Var) {
        this.S = m0Var;
        this.Q = m0Var.f31872o.M;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // q1.g0
    public final q1.q0 B(long j) {
        m0 m0Var = this.S;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        androidx.compose.ui.node.a aVar2 = m0Var.f31859a;
        androidx.compose.ui.node.a aVarR = aVar.r();
        int i4 = 2;
        if ((aVarR != null ? aVarR.T.f31861c : 0) == 2) {
            m0Var.f31860b = false;
        } else {
            androidx.compose.ui.node.a aVarR2 = aVar2.r();
            if ((aVarR2 != null ? aVarR2.T.f31861c : 0) == 4) {
                m0Var.f31860b = false;
            }
        }
        androidx.compose.ui.node.a aVarR3 = aVar2.r();
        if (aVarR3 != null) {
            m0 m0Var2 = aVarR3.T;
            if (this.E != 3 && !aVar2.R) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iD = t.f.d(m0Var2.f31861c);
            if (iD == 0 || iD == 1) {
                i4 = 1;
            } else if (iD != 2 && iD != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(s.f0.y(m0Var2.f31861c)));
            }
            this.E = i4;
        } else {
            this.E = 3;
        }
        if (aVar2.f1215c0 == 3) {
            aVar2.d();
        }
        p0(j);
        return this;
    }

    @Override // q1.q0, q1.g0
    public final Object F() {
        return this.Q;
    }

    @Override // s1.a
    public final void L() {
        n0.f fVarU;
        int i4;
        this.O = true;
        g0 g0Var = this.L;
        g0Var.h();
        m0 m0Var = this.S;
        boolean z2 = m0Var.f31866h;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        if (z2 && (i4 = (fVarU = aVar.u()).f28283c) > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                m0 m0Var2 = aVar2.T;
                if (m0Var2.f31865g && aVar2.q() == 1) {
                    j0 j0Var = m0Var2.f31873p;
                    kotlin.jvm.internal.m.c(j0Var);
                    j0 j0Var2 = m0Var2.f31873p;
                    m2.a aVar3 = j0Var2 != null ? j0Var2.I : null;
                    kotlin.jvm.internal.m.c(aVar3);
                    if (j0Var.p0(aVar3.f28095a)) {
                        androidx.compose.ui.node.a.N(aVar, false, 3);
                    }
                }
                i10++;
            } while (i10 < i4);
        }
        t tVar = g().f31907d0;
        kotlin.jvm.internal.m.c(tVar);
        if (m0Var.f31867i || (!this.F && !tVar.C && m0Var.f31866h)) {
            m0Var.f31866h = false;
            int i11 = m0Var.f31861c;
            m0Var.f31861c = 4;
            b1 b1VarB = f.B(aVar);
            m0Var.d(false);
            d1 snapshotObserver = ((t1.s) b1VarB).getSnapshotObserver();
            a0.m mVar = new a0.m(2, this, tVar, m0Var);
            snapshotObserver.getClass();
            if (aVar.f1214c != null) {
                snapshotObserver.a(aVar, snapshotObserver.f31805h, mVar);
            } else {
                snapshotObserver.a(aVar, snapshotObserver.f31802e, mVar);
            }
            m0Var.f31861c = i11;
            if (m0Var.f31869l && tVar.C) {
                requestLayout();
            }
            m0Var.f31867i = false;
        }
        if (g0Var.f31822d) {
            g0Var.f31823e = true;
        }
        if (g0Var.f31820b && g0Var.e()) {
            g0Var.g();
        }
        this.O = false;
    }

    @Override // s1.a
    public final boolean M() {
        return this.K;
    }

    @Override // s1.a
    public final void R() {
        androidx.compose.ui.node.a.N(this.S.f31859a, false, 3);
    }

    @Override // q1.g0
    public final int S(int i4) {
        n0();
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.S(i4);
    }

    @Override // q1.q0
    public final int T(q1.n nVar) {
        m0 m0Var = this.S;
        androidx.compose.ui.node.a aVarR = m0Var.f31859a.r();
        int i4 = aVarR != null ? aVarR.T.f31861c : 0;
        g0 g0Var = this.L;
        if (i4 == 2) {
            g0Var.f31821c = true;
        } else {
            androidx.compose.ui.node.a aVarR2 = m0Var.f31859a.r();
            if ((aVarR2 != null ? aVarR2.T.f31861c : 0) == 4) {
                g0Var.f31822d = true;
            }
        }
        this.F = true;
        p0 p0VarC0 = m0Var.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        int iT = p0VarC0.T(nVar);
        this.F = false;
        return iT;
    }

    @Override // q1.q0
    public final int X() {
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.X();
    }

    @Override // s1.a
    public final g0 a() {
        return this.L;
    }

    @Override // q1.q0
    public final int a0() {
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.a0();
    }

    @Override // q1.g0
    public final int c(int i4) {
        n0();
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.c(i4);
    }

    @Override // q1.q0
    public final void c0(long j, float f10, kg.c cVar) {
        m0 m0Var = this.S;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        androidx.compose.ui.node.a aVar2 = m0Var.f31859a;
        if (aVar.f1213b0) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        m0Var.f31861c = 4;
        this.G = true;
        this.R = false;
        if (!m2.i.a(j, this.J)) {
            if (m0Var.f31870m || m0Var.f31869l) {
                m0Var.f31866h = true;
            }
            l0();
        }
        b1 b1VarB = f.B(aVar2);
        if (m0Var.f31866h || !this.K) {
            m0Var.c(false);
            this.L.f31825g = false;
            d1 snapshotObserver = ((t1.s) b1VarB).getSnapshotObserver();
            i0 i0Var = new i0(m0Var, b1VarB, j);
            snapshotObserver.getClass();
            if (aVar2.f1214c != null) {
                snapshotObserver.a(aVar2, snapshotObserver.f31804g, i0Var);
            } else {
                snapshotObserver.a(aVar2, snapshotObserver.f31803f, i0Var);
            }
        } else {
            p0 p0VarC0 = m0Var.a().C0();
            kotlin.jvm.internal.m.c(p0VarC0);
            long j10 = p0VarC0.f30212e;
            long jA = cf.c1.a(((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L)));
            w0 w0Var = p0VarC0.E;
            if (!m2.i.a(p0VarC0.F, jA)) {
                p0VarC0.F = jA;
                j0 j0Var = w0Var.E.T.f31873p;
                if (j0Var != null) {
                    j0Var.l0();
                }
                o0.q0(w0Var);
            }
            o0();
        }
        this.J = j;
        m0Var.f31861c = 5;
    }

    @Override // s1.a
    public final void e(b0.d dVar) {
        n0.f fVarU = this.S.f31859a.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                j0 j0Var = ((androidx.compose.ui.node.a) objArr[i10]).T.f31873p;
                kotlin.jvm.internal.m.c(j0Var);
                dVar.invoke(j0Var);
                i10++;
            } while (i10 < i4);
        }
    }

    @Override // s1.a
    public final u g() {
        return (u) this.S.f31859a.S.f6747c;
    }

    @Override // s1.a
    public final a h() {
        m0 m0Var;
        androidx.compose.ui.node.a aVarR = this.S.f31859a.r();
        if (aVarR == null || (m0Var = aVarR.T) == null) {
            return null;
        }
        return m0Var.f31873p;
    }

    public final void h0() {
        boolean z2 = this.K;
        this.K = true;
        m0 m0Var = this.S;
        if (!z2 && m0Var.f31865g) {
            androidx.compose.ui.node.a.N(m0Var.f31859a, true, 2);
        }
        n0.f fVarU = m0Var.f31859a.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) objArr[i10];
                if (aVar.s() != Integer.MAX_VALUE) {
                    j0 j0Var = aVar.T.f31873p;
                    kotlin.jvm.internal.m.c(j0Var);
                    j0Var.h0();
                    androidx.compose.ui.node.a.Q(aVar);
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public final void j0() {
        if (this.K) {
            int i4 = 0;
            this.K = false;
            n0.f fVarU = this.S.f31859a.u();
            int i10 = fVarU.f28283c;
            if (i10 > 0) {
                Object[] objArr = fVarU.f28281a;
                do {
                    j0 j0Var = ((androidx.compose.ui.node.a) objArr[i4]).T.f31873p;
                    kotlin.jvm.internal.m.c(j0Var);
                    j0Var.j0();
                    i4++;
                } while (i4 < i10);
            }
        }
    }

    public final void l0() {
        n0.f fVarU;
        int i4;
        m0 m0Var = this.S;
        if (m0Var.f31871n <= 0 || (i4 = (fVarU = m0Var.f31859a.u()).f28283c) <= 0) {
            return;
        }
        Object[] objArr = fVarU.f28281a;
        int i10 = 0;
        do {
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) objArr[i10];
            m0 m0Var2 = aVar.T;
            if ((m0Var2.f31869l || m0Var2.f31870m) && !m0Var2.f31863e) {
                aVar.M(false);
            }
            j0 j0Var = m0Var2.f31873p;
            if (j0Var != null) {
                j0Var.l0();
            }
            i10++;
        } while (i10 < i4);
    }

    @Override // q1.g0
    public final int m(int i4) {
        n0();
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.m(i4);
    }

    public final void n0() {
        int i4;
        m0 m0Var = this.S;
        androidx.compose.ui.node.a.N(m0Var.f31859a, false, 3);
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        androidx.compose.ui.node.a aVarR = aVar.r();
        if (aVarR == null || aVar.f1215c0 != 3) {
            return;
        }
        int iD = t.f.d(aVarR.T.f31861c);
        if (iD != 0) {
            i4 = 2;
            if (iD != 2) {
                i4 = aVarR.f1215c0;
            }
        } else {
            i4 = 1;
        }
        aVar.f1215c0 = i4;
    }

    public final void o0() {
        m0 m0Var;
        int i4;
        this.R = true;
        androidx.compose.ui.node.a aVarR = this.S.f31859a.r();
        if (!this.K) {
            h0();
            if (this.f31849f && aVarR != null) {
                aVarR.M(false);
            }
        }
        if (aVarR == null) {
            this.D = 0;
        } else if (!this.f31849f && ((i4 = (m0Var = aVarR.T).f31861c) == 3 || i4 == 4)) {
            if (this.D != Integer.MAX_VALUE) {
                throw new IllegalStateException("Place was called on a node which was placed already");
            }
            int i10 = m0Var.j;
            this.D = i10;
            m0Var.j = i10 + 1;
        }
        L();
    }

    public final boolean p0(long j) {
        m0 m0Var = this.S;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        androidx.compose.ui.node.a aVar2 = m0Var.f31859a;
        if (aVar.f1213b0) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        aVar2.R = aVar2.R || (aVarR != null && aVarR.R);
        if (!aVar2.T.f31865g) {
            m2.a aVar3 = this.I;
            if (aVar3 == null ? false : m2.a.b(aVar3.f28095a, j)) {
                b1 b1Var = aVar2.E;
                if (b1Var != null) {
                    ((t1.s) b1Var).f(aVar2, true);
                }
                aVar2.S();
                return false;
            }
        }
        this.I = new m2.a(j);
        g0(j);
        this.L.f31824f = false;
        n0.f fVarU = aVar2.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                j0 j0Var = ((androidx.compose.ui.node.a) objArr[i10]).T.f31873p;
                kotlin.jvm.internal.m.c(j0Var);
                j0Var.L.f31821c = false;
                i10++;
            } while (i10 < i4);
        }
        long jA = this.H ? this.f30210c : cf.e1.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.H = true;
        p0 p0VarC0 = m0Var.a().C0();
        if (!(p0VarC0 != null)) {
            throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
        }
        m0Var.f31861c = 2;
        m0Var.f31865g = false;
        d1 snapshotObserver = ((t1.s) f.B(aVar2)).getSnapshotObserver();
        l0 l0Var = new l0(m0Var, j);
        snapshotObserver.getClass();
        if (aVar2.f1214c != null) {
            snapshotObserver.a(aVar2, snapshotObserver.f31799b, l0Var);
        } else {
            snapshotObserver.a(aVar2, snapshotObserver.f31800c, l0Var);
        }
        m0Var.f31866h = true;
        m0Var.f31867i = true;
        if (f.x(aVar2)) {
            m0Var.f31863e = true;
            m0Var.f31864f = true;
        } else {
            m0Var.f31862d = true;
        }
        m0Var.f31861c = 5;
        f0(cf.e1.a(p0VarC0.f30208a, p0VarC0.f30209b));
        return (((int) (jA >> 32)) == p0VarC0.f30208a && ((int) (4294967295L & jA)) == p0VarC0.f30209b) ? false : true;
    }

    @Override // q1.g0
    public final int r(int i4) {
        n0();
        p0 p0VarC0 = this.S.a().C0();
        kotlin.jvm.internal.m.c(p0VarC0);
        return p0VarC0.r(i4);
    }

    @Override // s1.a
    public final void requestLayout() {
        this.S.f31859a.M(false);
    }
}
