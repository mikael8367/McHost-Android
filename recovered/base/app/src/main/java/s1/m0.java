package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.a f31859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31860b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31867i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f31868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f31869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f31871n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j0 f31873p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31861c = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k0 f31872o = new k0(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f31874q = cf.v.b(0, 0, 15);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f0 f31875r = new f0(this, 2);

    public m0(androidx.compose.ui.node.a aVar) {
        this.f31859a = aVar;
    }

    public final w0 a() {
        return (w0) this.f31859a.S.f6748d;
    }

    public final void b(int i4) {
        int i10 = this.f31871n;
        this.f31871n = i4;
        if ((i10 == 0) != (i4 == 0)) {
            androidx.compose.ui.node.a aVarR = this.f31859a.r();
            m0 m0Var = aVarR != null ? aVarR.T : null;
            if (m0Var != null) {
                if (i4 == 0) {
                    m0Var.b(m0Var.f31871n - 1);
                } else {
                    m0Var.b(m0Var.f31871n + 1);
                }
            }
        }
    }

    public final void c(boolean z2) {
        if (this.f31870m != z2) {
            this.f31870m = z2;
            if (z2 && !this.f31869l) {
                b(this.f31871n + 1);
            } else {
                if (z2 || this.f31869l) {
                    return;
                }
                b(this.f31871n - 1);
            }
        }
    }

    public final void d(boolean z2) {
        if (this.f31869l != z2) {
            this.f31869l = z2;
            if (z2 && !this.f31870m) {
                b(this.f31871n + 1);
            } else {
                if (z2 || this.f31870m) {
                    return;
                }
                b(this.f31871n - 1);
            }
        }
    }

    public final void e() {
        k0 k0Var = this.f31872o;
        m0 m0Var = k0Var.f31855a0;
        Object obj = k0Var.M;
        androidx.compose.ui.node.a aVar = this.f31859a;
        if ((obj != null || m0Var.a().F() != null) && k0Var.L) {
            k0Var.L = false;
            k0Var.M = m0Var.a().F();
            androidx.compose.ui.node.a aVarR = aVar.r();
            if (aVarR != null) {
                androidx.compose.ui.node.a.P(aVarR, false, 3);
            }
        }
        j0 j0Var = this.f31873p;
        if (j0Var != null) {
            m0 m0Var2 = j0Var.S;
            if (j0Var.Q == null) {
                p0 p0VarC0 = m0Var2.a().C0();
                kotlin.jvm.internal.m.c(p0VarC0);
                if (p0VarC0.E.F() == null) {
                    return;
                }
            }
            if (j0Var.P) {
                j0Var.P = false;
                p0 p0VarC1 = m0Var2.a().C0();
                kotlin.jvm.internal.m.c(p0VarC1);
                j0Var.Q = p0VarC1.E.F();
                if (f.x(aVar)) {
                    androidx.compose.ui.node.a aVarR2 = aVar.r();
                    if (aVarR2 != null) {
                        androidx.compose.ui.node.a.P(aVarR2, false, 3);
                        return;
                    }
                    return;
                }
                androidx.compose.ui.node.a aVarR3 = aVar.r();
                if (aVarR3 != null) {
                    androidx.compose.ui.node.a.N(aVarR3, false, 3);
                }
            }
        }
    }
}
