package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends m0 {
    public int J;
    public boolean K;

    @Override // x.m0
    public final boolean A0() {
        return this.K;
    }

    @Override // x.m0, s1.y
    public final int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.J == 1 ? g0Var.S(i4) : g0Var.c(i4);
    }

    @Override // x.m0, s1.y
    public final int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.J == 1 ? g0Var.S(i4) : g0Var.c(i4);
    }

    @Override // x.m0
    public final long z0(q1.g0 g0Var, long j) {
        int iS = this.J == 1 ? g0Var.S(m2.a.h(j)) : g0Var.c(m2.a.h(j));
        if (iS < 0) {
            iS = 0;
        }
        if (iS >= 0) {
            return kj.d.f(0, Integer.MAX_VALUE, iS, iS);
        }
        throw new IllegalArgumentException(s.f0.n("height(", iS, ") must be >= 0").toString());
    }
}
