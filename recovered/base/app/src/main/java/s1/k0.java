package s1;

import com.google.android.gms.internal.ads.c10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends q1.q0 implements q1.g0, a {
    public boolean E;
    public boolean F;
    public boolean H;
    public long I;
    public kg.c J;
    public float K;
    public boolean L;
    public Object M;
    public boolean N;
    public boolean O;
    public final g0 P;
    public final n0.f Q;
    public boolean R;
    public boolean S;
    public final f0 T;
    public float U;
    public boolean V;
    public kg.c W;
    public long X;
    public float Y;
    public final a0.g Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ m0 f31855a0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31856f;
    public int C = Integer.MAX_VALUE;
    public int D = Integer.MAX_VALUE;
    public int G = 3;

    public k0(m0 m0Var) {
        this.f31855a0 = m0Var;
        long j = m2.i.f28110b;
        this.I = j;
        this.L = true;
        this.P = new g0(this, 0);
        this.Q = new n0.f(new k0[16]);
        this.R = true;
        this.T = new f0(this, 1);
        this.X = j;
        this.Z = new a0.g(17, m0Var, this);
    }

    @Override // q1.g0
    public final q1.q0 B(long j) {
        int i4;
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        if (aVar.f1215c0 == 3) {
            aVar.d();
        }
        if (f.x(aVar)) {
            j0 j0Var = m0Var.f31873p;
            kotlin.jvm.internal.m.c(j0Var);
            j0Var.E = 3;
            j0Var.B(j);
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        if (aVarR != null) {
            m0 m0Var2 = aVarR.T;
            if (this.G != 3 && !aVar.R) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iD = t.f.d(m0Var2.f31861c);
            if (iD != 0) {
                i4 = 2;
                if (iD != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(s.f0.y(m0Var2.f31861c)));
                }
            } else {
                i4 = 1;
            }
            this.G = i4;
        } else {
            this.G = 3;
        }
        r0(j);
        return this;
    }

    @Override // q1.q0, q1.g0
    public final Object F() {
        return this.M;
    }

    @Override // s1.a
    public final void L() {
        n0.f fVarU;
        int i4;
        boolean zR0;
        this.S = true;
        g0 g0Var = this.P;
        g0Var.h();
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        if (m0Var.f31863e && (i4 = (fVarU = aVar.u()).f28283c) > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                m0 m0Var2 = aVar2.T;
                if (m0Var2.f31862d) {
                    k0 k0Var = m0Var2.f31872o;
                    if (k0Var.G == 1) {
                        m2.a aVar3 = k0Var.E ? new m2.a(k0Var.f30211d) : null;
                        if (aVar3 != null) {
                            if (aVar2.f1215c0 == 3) {
                                aVar2.d();
                            }
                            zR0 = aVar2.T.f31872o.r0(aVar3.f28095a);
                        } else {
                            zR0 = false;
                        }
                        if (zR0) {
                            androidx.compose.ui.node.a.P(aVar, false, 3);
                        }
                    }
                }
                i10++;
            } while (i10 < i4);
        }
        if (m0Var.f31864f || (!this.H && !g().C && m0Var.f31863e)) {
            m0Var.f31863e = false;
            int i11 = m0Var.f31861c;
            m0Var.f31861c = 3;
            m0Var.d(false);
            d1 snapshotObserver = ((t1.s) f.B(aVar)).getSnapshotObserver();
            snapshotObserver.a(aVar, snapshotObserver.f31802e, this.T);
            m0Var.f31861c = i11;
            if (g().C && m0Var.f31869l) {
                requestLayout();
            }
            m0Var.f31864f = false;
        }
        if (g0Var.f31822d) {
            g0Var.f31823e = true;
        }
        if (g0Var.f31820b && g0Var.e()) {
            g0Var.g();
        }
        this.S = false;
    }

    @Override // s1.a
    public final boolean M() {
        return this.N;
    }

    @Override // s1.a
    public final void R() {
        androidx.compose.ui.node.a.P(this.f31855a0.f31859a, false, 3);
    }

    @Override // q1.g0
    public final int S(int i4) {
        o0();
        return this.f31855a0.a().S(i4);
    }

    @Override // q1.q0
    public final int T(q1.n nVar) {
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        androidx.compose.ui.node.a aVarR = aVar.r();
        int i4 = aVarR != null ? aVarR.T.f31861c : 0;
        g0 g0Var = this.P;
        if (i4 == 1) {
            g0Var.f31821c = true;
        } else {
            androidx.compose.ui.node.a aVarR2 = aVar.r();
            if ((aVarR2 != null ? aVarR2.T.f31861c : 0) == 3) {
                g0Var.f31822d = true;
            }
        }
        this.H = true;
        int iT = m0Var.a().T(nVar);
        this.H = false;
        return iT;
    }

    @Override // q1.q0
    public final int X() {
        return this.f31855a0.a().X();
    }

    @Override // s1.a
    public final g0 a() {
        return this.P;
    }

    @Override // q1.q0
    public final int a0() {
        return this.f31855a0.a().a0();
    }

    @Override // q1.g0
    public final int c(int i4) {
        o0();
        return this.f31855a0.a().c(i4);
    }

    @Override // q1.q0
    public final void c0(long j, float f10, kg.c cVar) {
        q1.p0 placementScope;
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        this.O = true;
        if (!m2.i.a(j, this.I)) {
            if (m0Var.f31870m || m0Var.f31869l) {
                m0Var.f31863e = true;
            }
            n0();
        }
        if (f.x(aVar)) {
            w0 w0Var = m0Var.a().G;
            if (w0Var == null || (placementScope = w0Var.D) == null) {
                placementScope = ((t1.s) f.B(aVar)).getPlacementScope();
            }
            j0 j0Var = m0Var.f31873p;
            kotlin.jvm.internal.m.c(j0Var);
            androidx.compose.ui.node.a aVarR = aVar.r();
            if (aVarR != null) {
                aVarR.T.j = 0;
            }
            j0Var.D = Integer.MAX_VALUE;
            q1.p0.d(placementScope, j0Var, (int) (j >> 32), (int) (4294967295L & j));
        }
        j0 j0Var2 = m0Var.f31873p;
        if (j0Var2 != null && !j0Var2.G) {
            throw new IllegalArgumentException("Error: Placement happened before lookahead.");
        }
        q0(j, f10, cVar);
    }

    @Override // s1.a
    public final void e(b0.d dVar) {
        n0.f fVarU = this.f31855a0.f31859a.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                dVar.invoke(((androidx.compose.ui.node.a) objArr[i10]).T.f31872o);
                i10++;
            } while (i10 < i4);
        }
    }

    @Override // s1.a
    public final u g() {
        return (u) this.f31855a0.f31859a.S.f6747c;
    }

    @Override // s1.a
    public final a h() {
        m0 m0Var;
        androidx.compose.ui.node.a aVarR = this.f31855a0.f31859a.r();
        if (aVarR == null || (m0Var = aVarR.T) == null) {
            return null;
        }
        return m0Var.f31872o;
    }

    public final List h0() {
        androidx.compose.ui.node.a aVar = this.f31855a0.f31859a;
        aVar.X();
        boolean z2 = this.R;
        n0.f fVar = this.Q;
        if (!z2) {
            return fVar.e();
        }
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if (fVar.f28283c <= i10) {
                    fVar.b(aVar2.T.f31872o);
                } else {
                    fVar.o(i10, aVar2.T.f31872o);
                }
                i10++;
            } while (i10 < i4);
        }
        fVar.n(((n0.c) aVar.m()).f28275a.f28283c, fVar.f28283c);
        this.R = false;
        return fVar.e();
    }

    public final void j0() {
        boolean z2 = this.N;
        this.N = true;
        androidx.compose.ui.node.a aVar = this.f31855a0.f31859a;
        if (!z2) {
            m0 m0Var = aVar.T;
            if (m0Var.f31862d) {
                androidx.compose.ui.node.a.P(aVar, true, 2);
            } else if (m0Var.f31865g) {
                androidx.compose.ui.node.a.N(aVar, true, 2);
            }
        }
        c10 c10Var = aVar.S;
        w0 w0Var = ((u) c10Var.f6747c).F;
        for (w0 w0Var2 = (w0) c10Var.f6748d; !kotlin.jvm.internal.m.a(w0Var2, w0Var) && w0Var2 != null; w0Var2 = w0Var2.F) {
            if (w0Var2.V) {
                w0Var2.J0();
            }
        }
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if (aVar2.s() != Integer.MAX_VALUE) {
                    aVar2.T.f31872o.j0();
                    androidx.compose.ui.node.a.Q(aVar2);
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public final void l0() {
        if (this.N) {
            int i4 = 0;
            this.N = false;
            n0.f fVarU = this.f31855a0.f31859a.u();
            int i10 = fVarU.f28283c;
            if (i10 > 0) {
                Object[] objArr = fVarU.f28281a;
                do {
                    ((androidx.compose.ui.node.a) objArr[i4]).T.f31872o.l0();
                    i4++;
                } while (i4 < i10);
            }
        }
    }

    @Override // q1.g0
    public final int m(int i4) {
        o0();
        return this.f31855a0.a().m(i4);
    }

    public final void n0() {
        n0.f fVarU;
        int i4;
        m0 m0Var = this.f31855a0;
        if (m0Var.f31871n <= 0 || (i4 = (fVarU = m0Var.f31859a.u()).f28283c) <= 0) {
            return;
        }
        Object[] objArr = fVarU.f28281a;
        int i10 = 0;
        do {
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) objArr[i10];
            m0 m0Var2 = aVar.T;
            if ((m0Var2.f31869l || m0Var2.f31870m) && !m0Var2.f31863e) {
                aVar.O(false);
            }
            m0Var2.f31872o.n0();
            i10++;
        } while (i10 < i4);
    }

    public final void o0() {
        int i4;
        androidx.compose.ui.node.a aVar = this.f31855a0.f31859a;
        androidx.compose.ui.node.a.P(aVar, false, 3);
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

    public final void p0() {
        this.V = true;
        androidx.compose.ui.node.a aVar = this.f31855a0.f31859a;
        androidx.compose.ui.node.a aVarR = aVar.r();
        float f10 = g().Q;
        c10 c10Var = aVar.S;
        w0 w0Var = (w0) c10Var.f6748d;
        u uVar = (u) c10Var.f6747c;
        while (w0Var != uVar) {
            kotlin.jvm.internal.m.d(w0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            a0 a0Var = (a0) w0Var;
            f10 += a0Var.Q;
            w0Var = a0Var.F;
        }
        if (f10 != this.U) {
            this.U = f10;
            if (aVarR != null) {
                aVarR.I();
            }
            if (aVarR != null) {
                aVarR.x();
            }
        }
        if (!this.N) {
            if (aVarR != null) {
                aVarR.x();
            }
            j0();
            if (this.f31856f && aVarR != null) {
                aVarR.O(false);
            }
        }
        if (aVarR == null) {
            this.D = 0;
        } else if (!this.f31856f) {
            m0 m0Var = aVarR.T;
            if (m0Var.f31861c == 3) {
                if (this.D != Integer.MAX_VALUE) {
                    throw new IllegalStateException("Place was called on a node which was placed already");
                }
                int i4 = m0Var.f31868k;
                this.D = i4;
                m0Var.f31868k = i4 + 1;
            }
        }
        L();
    }

    public final void q0(long j, float f10, kg.c cVar) {
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        if (aVar.f1213b0) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        m0Var.f31861c = 3;
        this.I = j;
        this.K = f10;
        this.J = cVar;
        this.F = true;
        this.V = false;
        b1 b1VarB = f.B(aVar);
        if (m0Var.f31863e || !this.N) {
            this.P.f31825g = false;
            m0Var.c(false);
            this.W = cVar;
            this.X = j;
            this.Y = f10;
            d1 snapshotObserver = ((t1.s) b1VarB).getSnapshotObserver();
            snapshotObserver.a(aVar, snapshotObserver.f31803f, this.Z);
            this.W = null;
        } else {
            w0 w0VarA = m0Var.a();
            long j10 = w0VarA.f30212e;
            int i4 = m2.i.f28111c;
            w0VarA.P0(cf.c1.a(((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L))), f10, cVar);
            p0();
        }
        m0Var.f31861c = 5;
    }

    @Override // q1.g0
    public final int r(int i4) {
        o0();
        return this.f31855a0.a().r(i4);
    }

    public final boolean r0(long j) {
        m0 m0Var = this.f31855a0;
        androidx.compose.ui.node.a aVar = m0Var.f31859a;
        if (aVar.f1213b0) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        b1 b1VarB = f.B(aVar);
        androidx.compose.ui.node.a aVarR = aVar.r();
        boolean z2 = true;
        aVar.R = aVar.R || (aVarR != null && aVarR.R);
        if (!aVar.T.f31862d && m2.a.b(this.f30211d, j)) {
            ((t1.s) b1VarB).f(aVar, false);
            aVar.S();
            return false;
        }
        this.P.f31824f = false;
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                ((androidx.compose.ui.node.a) objArr[i10]).T.f31872o.P.f31821c = false;
                i10++;
            } while (i10 < i4);
        }
        this.E = true;
        long j10 = m0Var.a().f30210c;
        g0(j);
        if (m0Var.f31861c != 5) {
            throw new IllegalStateException("layout state is not idle before measure starts");
        }
        m0Var.f31861c = 1;
        m0Var.f31862d = false;
        m0Var.f31874q = j;
        d1 snapshotObserver = ((t1.s) f.B(aVar)).getSnapshotObserver();
        snapshotObserver.a(aVar, snapshotObserver.f31800c, m0Var.f31875r);
        if (m0Var.f31861c == 1) {
            m0Var.f31863e = true;
            m0Var.f31864f = true;
            m0Var.f31861c = 5;
        }
        if (m2.k.a(m0Var.a().f30210c, j10) && m0Var.a().f30208a == this.f30208a && m0Var.a().f30209b == this.f30209b) {
            z2 = false;
        }
        f0(cf.e1.a(m0Var.a().f30208a, m0Var.a().f30209b));
        return z2;
    }

    @Override // s1.a
    public final void requestLayout() {
        this.f31855a0.f31859a.O(false);
    }
}
