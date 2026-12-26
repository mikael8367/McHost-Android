package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends m0 {
    public int J;
    public boolean K;

    @Override // x.m0
    public final boolean A0() {
        return this.K;
    }

    @Override // x.m0, s1.y
    public final int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.J == 1 ? g0Var.m(i4) : g0Var.r(i4);
    }

    @Override // x.m0, s1.y
    public final int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.J == 1 ? g0Var.m(i4) : g0Var.r(i4);
    }

    @Override // x.m0
    public final long z0(q1.g0 g0Var, long j) {
        int iM = this.J == 1 ? g0Var.m(m2.a.g(j)) : g0Var.r(m2.a.g(j));
        if (iM < 0) {
            iM = 0;
        }
        if (iM >= 0) {
            return kj.d.f(iM, iM, 0, Integer.MAX_VALUE);
        }
        throw new IllegalArgumentException(s.f0.n("width(", iM, ") must be >= 0").toString());
    }
}
