package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends w0 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final d1.g f31791e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public y f31792c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public z f31793d0;

    static {
        d1.g gVarG = d1.h0.g();
        int i4 = d1.u.f19350h;
        gVarG.s(d1.u.f19347e);
        gVarG.z(1.0f);
        gVarG.A(1);
        f31791e0 = gVarG;
    }

    public a0(androidx.compose.ui.node.a aVar, y yVar) {
        super(aVar);
        this.f31792c0 = yVar;
        this.f31793d0 = aVar.f1214c != null ? new z(this) : null;
    }

    @Override // q1.g0
    public final q1.q0 B(long j) {
        g0(j);
        y yVar = this.f31792c0;
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        R0(yVar.e(this, w0Var, j));
        M0();
        return this;
    }

    @Override // s1.w0
    public final p0 C0() {
        return this.f31793d0;
    }

    @Override // s1.w0
    public final x0.n E0() {
        return ((x0.n) this.f31792c0).f35301a;
    }

    @Override // s1.w0
    public final void O0(d1.s sVar) {
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        w0Var.w0(sVar);
        if (((t1.s) f.B(this.E)).getShowLayoutBounds()) {
            x0(sVar, f31791e0);
        }
    }

    @Override // q1.g0
    public final int S(int i4) {
        y yVar = this.f31792c0;
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        return yVar.a(this, w0Var, i4);
    }

    @Override // q1.g0
    public final int c(int i4) {
        y yVar = this.f31792c0;
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        return yVar.g(this, w0Var, i4);
    }

    @Override // q1.q0
    public final void c0(long j, float f10, kg.c cVar) {
        P0(j, f10, cVar);
        if (this.f31881f) {
            return;
        }
        N0();
        o0().b();
    }

    @Override // s1.o0
    public final int h0(q1.n nVar) {
        z zVar = this.f31793d0;
        if (zVar == null) {
            return f.c(this, nVar);
        }
        Integer num = (Integer) zVar.J.get(nVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // q1.g0
    public final int m(int i4) {
        y yVar = this.f31792c0;
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        return yVar.c(this, w0Var, i4);
    }

    @Override // q1.g0
    public final int r(int i4) {
        y yVar = this.f31792c0;
        w0 w0Var = this.F;
        kotlin.jvm.internal.m.c(w0Var);
        return yVar.h(this, w0Var, i4);
    }

    @Override // s1.w0
    public final void z0() {
        if (this.f31793d0 == null) {
            this.f31793d0 = new z(this);
        }
    }
}
