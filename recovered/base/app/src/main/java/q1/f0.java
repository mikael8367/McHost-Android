package q1;

import af.x2;
import cf.c1;
import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1.p0 f30183a;

    public f0(s1.p0 p0Var) {
        this.f30183a = p0Var;
    }

    @Override // q1.r
    public final long D(long j) {
        return c1.c.g(this.f30183a.E.D(j), a());
    }

    @Override // q1.r
    public final r G() {
        s1.p0 p0VarC0;
        if (!i()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        s1.w0 w0Var = ((s1.w0) this.f30183a.E.E.S.f6748d).G;
        if (w0Var == null || (p0VarC0 = w0Var.C0()) == null) {
            return null;
        }
        return p0VarC0.H;
    }

    @Override // q1.r
    public final void K(r rVar, float[] fArr) {
        this.f30183a.E.K(rVar, fArr);
    }

    @Override // q1.r
    public final long Q(long j) {
        return this.f30183a.E.Q(c1.c.g(j, a()));
    }

    public final long a() {
        s1.p0 p0Var = this.f30183a;
        s1.p0 p0VarG = v0.g(p0Var);
        f0 f0Var = p0VarG.H;
        int i4 = c1.c.f2939e;
        long j = c1.c.f2936b;
        return c1.c.f(k(f0Var, j), p0Var.E.k(p0VarG.E, j));
    }

    @Override // q1.r
    public final long d(long j) {
        return this.f30183a.E.d(c1.c.g(j, a()));
    }

    @Override // q1.r
    public final boolean i() {
        return this.f30183a.E.E0().I;
    }

    @Override // q1.r
    public final long k(r rVar, long j) {
        boolean z2 = rVar instanceof f0;
        s1.p0 p0Var = this.f30183a;
        if (!z2) {
            s1.p0 p0VarG = v0.g(p0Var);
            long jK = k(p0VarG.H, j);
            s1.w0 w0Var = p0VarG.E;
            w0Var.getClass();
            return c1.c.g(jK, w0Var.k(rVar, c1.c.f2936b));
        }
        s1.p0 p0Var2 = ((f0) rVar).f30183a;
        s1.w0 w0Var2 = p0Var2.E;
        w0Var2.L0();
        s1.p0 p0VarC0 = p0Var.E.A0(w0Var2).C0();
        if (p0VarC0 != null) {
            long jU0 = p0Var2.u0(p0VarC0);
            long jA = c1.a(x2.q(c1.c.d(j)), x2.q(c1.c.e(j)));
            long jA2 = c1.a(((int) (jU0 >> 32)) + ((int) (jA >> 32)), ((int) (jU0 & 4294967295L)) + ((int) (jA & 4294967295L)));
            long jU1 = p0Var.u0(p0VarC0);
            long jA3 = c1.a(((int) (jA2 >> 32)) - ((int) (jU1 >> 32)), ((int) (jA2 & 4294967295L)) - ((int) (jU1 & 4294967295L)));
            return d9.a.a((int) (jA3 >> 32), (int) (jA3 & 4294967295L));
        }
        s1.p0 p0VarG2 = v0.g(p0Var2);
        long jU2 = p0Var2.u0(p0VarG2);
        long j10 = p0VarG2.F;
        long jA4 = c1.a(((int) (jU2 >> 32)) + ((int) (j10 >> 32)), ((int) (jU2 & 4294967295L)) + ((int) (j10 & 4294967295L)));
        long jA5 = c1.a(x2.q(c1.c.d(j)), x2.q(c1.c.e(j)));
        long jA6 = c1.a(((int) (jA4 >> 32)) + ((int) (jA5 >> 32)), ((int) (jA4 & 4294967295L)) + ((int) (jA5 & 4294967295L)));
        long jU3 = p0Var.u0(v0.g(p0Var));
        long j11 = v0.g(p0Var).F;
        long jA7 = c1.a(((int) (jU3 >> 32)) + ((int) (j11 >> 32)), ((int) (jU3 & 4294967295L)) + ((int) (j11 & 4294967295L)));
        long jA8 = c1.a(((int) (jA6 >> 32)) - ((int) (jA7 >> 32)), ((int) (jA6 & 4294967295L)) - ((int) (jA7 & 4294967295L)));
        s1.w0 w0Var3 = v0.g(p0Var).E.G;
        kotlin.jvm.internal.m.c(w0Var3);
        s1.w0 w0Var4 = p0VarG2.E.G;
        kotlin.jvm.internal.m.c(w0Var4);
        return w0Var3.k(w0Var4, d9.a.a((int) (jA8 >> 32), (int) (jA8 & 4294967295L)));
    }

    @Override // q1.r
    public final long l() {
        s1.p0 p0Var = this.f30183a;
        return e1.a(p0Var.f30208a, p0Var.f30209b);
    }

    @Override // q1.r
    public final c1.d y(r rVar, boolean z2) {
        return this.f30183a.E.y(rVar, z2);
    }
}
