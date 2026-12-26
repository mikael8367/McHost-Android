package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements f1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1.b f31833a = new f1.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f31834b;

    @Override // f1.d
    public final void A(d1.g0 g0Var, d1.q qVar, float f10, f1.e eVar, int i4) {
        this.f31833a.A(g0Var, qVar, f10, eVar, i4);
    }

    @Override // f1.d
    public final void C(long j, long j10, long j11, float f10, int i4) {
        this.f31833a.C(j, j10, j11, f10, i4);
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f31833a.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f31833a.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return f10 / this.f31833a.b();
    }

    @Override // f1.d
    public final void U(float f10, long j, long j10) {
        this.f31833a.U(f10, j, j10);
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f31833a.b() * f10;
    }

    @Override // f1.d
    public final com.google.android.gms.internal.p000firebaseauthapi.f Z() {
        return this.f31833a.f21508b;
    }

    public final void a() {
        d1.s sVarH = this.f31833a.f21508b.h();
        m mVar = this.f31834b;
        kotlin.jvm.internal.m.c(mVar);
        x0.n nVar = (x0.n) mVar;
        x0.n nVarF = nVar.f35301a.f35306f;
        if (nVarF != null && (nVarF.f35304d & 4) != 0) {
            while (true) {
                if (nVarF != null) {
                    int i4 = nVarF.f35303c;
                    if ((i4 & 2) == 0) {
                        if ((i4 & 4) != 0) {
                            break;
                        } else {
                            nVarF = nVarF.f35306f;
                        }
                    }
                }
                nVarF = null;
                break;
            }
        } else {
            nVarF = null;
            break;
        }
        if (nVarF == null) {
            w0 w0VarZ = f.z(mVar, 4);
            if (w0VarZ.E0() == nVar.f35301a) {
                w0VarZ = w0VarZ.F;
                kotlin.jvm.internal.m.c(w0VarZ);
            }
            w0VarZ.O0(sVarH);
            return;
        }
        n0.f fVar = null;
        while (nVarF != null) {
            if (nVarF instanceof o) {
                o oVar = (o) nVarF;
                w0 w0VarZ2 = f.z(oVar, 4);
                long jK = cf.e1.K(w0VarZ2.f30210c);
                androidx.compose.ui.node.a aVar = w0VarZ2.E;
                aVar.getClass();
                ((t1.s) f.B(aVar)).getSharedDrawScope().c(sVarH, jK, w0VarZ2, oVar);
            } else if ((nVarF.f35303c & 4) != 0 && (nVarF instanceof n)) {
                int i10 = 0;
                for (x0.n nVar2 = ((n) nVarF).K; nVar2 != null; nVar2 = nVar2.f35306f) {
                    if ((nVar2.f35303c & 4) != 0) {
                        i10++;
                        if (i10 == 1) {
                            nVarF = nVar2;
                        } else {
                            if (fVar == null) {
                                fVar = new n0.f(new x0.n[16]);
                            }
                            if (nVarF != null) {
                                fVar.b(nVarF);
                                nVarF = null;
                            }
                            fVar.b(nVar2);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            nVarF = f.f(fVar);
        }
    }

    @Override // m2.b
    public final float b() {
        return this.f31833a.b();
    }

    public final void c(d1.s sVar, long j, w0 w0Var, o oVar) {
        o oVar2 = this.f31834b;
        this.f31834b = oVar;
        m2.l lVar = w0Var.E.O;
        f1.b bVar = this.f31833a;
        f1.a aVar = bVar.f21507a;
        m2.b bVar2 = aVar.f21503a;
        m2.l lVar2 = aVar.f21504b;
        d1.s sVar2 = aVar.f21505c;
        long j10 = aVar.f21506d;
        aVar.f21503a = w0Var;
        aVar.f21504b = lVar;
        aVar.f21505c = sVar;
        aVar.f21506d = j;
        sVar.g();
        oVar.i(this);
        sVar.q();
        f1.a aVar2 = bVar.f21507a;
        aVar2.f21503a = bVar2;
        aVar2.f21504b = lVar2;
        aVar2.f21505c = sVar2;
        aVar2.f21506d = j10;
        this.f31834b = oVar2;
    }

    public final void d(d1.g0 g0Var, long j, f1.e eVar) {
        f1.b bVar = this.f31833a;
        bVar.f21507a.f21505c.k(g0Var, f1.b.a(bVar, j, eVar, 1.0f, 3));
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f31833a.d0(f10);
    }

    public final void e(d1.q qVar, long j, long j10, float f10, f1.e eVar) {
        f1.b bVar = this.f31833a;
        bVar.f21507a.f21505c.a(c1.c.d(j), c1.c.e(j), c1.f.d(j10) + c1.c.d(j), c1.f.b(j10) + c1.c.e(j), bVar.c(qVar, eVar, f10, null, 3, 1));
    }

    @Override // f1.d
    public final long e0() {
        return this.f31833a.e0();
    }

    @Override // f1.d
    public final long f() {
        return this.f31833a.f();
    }

    public final void g(d1.q qVar, long j, long j10, long j11, float f10, f1.e eVar) {
        f1.b bVar = this.f31833a;
        bVar.f21507a.f21505c.e(c1.c.d(j), c1.c.e(j), c1.f.d(j10) + c1.c.d(j), c1.f.b(j10) + c1.c.e(j), c1.a.b(j11), c1.a.c(j11), bVar.c(qVar, eVar, f10, null, 3, 1));
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f31833a.getFontScale();
    }

    @Override // f1.d
    public final m2.l getLayoutDirection() {
        return this.f31833a.f21507a.f21504b;
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f31833a.i0(j);
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f31833a.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f31833a.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f31833a.o(j);
    }

    @Override // f1.d
    public final void u(long j, long j10, long j11, float f10, f1.e eVar, int i4) {
        this.f31833a.u(j, j10, j11, f10, eVar, i4);
    }

    @Override // f1.d
    public final void v(d1.f fVar, long j, long j10, long j11, long j12, float f10, d1.m mVar, int i4) {
        this.f31833a.v(fVar, j, j10, j11, j12, f10, mVar, i4);
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f31833a.w(j);
    }
}
