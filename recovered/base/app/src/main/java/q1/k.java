package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f30191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30193d;

    public /* synthetic */ k(g0 g0Var, int i4, int i10, int i11) {
        this.f30190a = i11;
        this.f30191b = g0Var;
        this.f30192c = i4;
        this.f30193d = i10;
    }

    @Override // q1.g0
    public final q0 B(long j) {
        switch (this.f30190a) {
            case 0:
                int i4 = this.f30193d;
                int i10 = this.f30192c;
                g0 g0Var = this.f30191b;
                if (i4 == 1) {
                    return new m(i10 == 2 ? g0Var.r(m2.a.g(j)) : g0Var.m(m2.a.g(j)), m2.a.c(j) ? m2.a.g(j) : 32767, 0);
                }
                return new m(m2.a.d(j) ? m2.a.h(j) : 32767, i10 == 2 ? g0Var.c(m2.a.h(j)) : g0Var.S(m2.a.h(j)), 0);
            case 1:
                int i11 = this.f30193d;
                int i12 = this.f30192c;
                g0 g0Var2 = this.f30191b;
                if (i11 == 1) {
                    return new m(i12 == 2 ? g0Var2.r(m2.a.g(j)) : g0Var2.m(m2.a.g(j)), m2.a.c(j) ? m2.a.g(j) : 32767, 1);
                }
                return new m(m2.a.d(j) ? m2.a.h(j) : 32767, i12 == 2 ? g0Var2.c(m2.a.h(j)) : g0Var2.S(m2.a.h(j)), 1);
            default:
                int i13 = this.f30193d;
                int i14 = this.f30192c;
                g0 g0Var3 = this.f30191b;
                if (i13 == 1) {
                    return new m(i14 == 2 ? g0Var3.r(m2.a.g(j)) : g0Var3.m(m2.a.g(j)), m2.a.c(j) ? m2.a.g(j) : 32767, 2);
                }
                return new m(m2.a.d(j) ? m2.a.h(j) : 32767, i14 == 2 ? g0Var3.c(m2.a.h(j)) : g0Var3.S(m2.a.h(j)), 2);
        }
    }

    @Override // q1.g0
    public final Object F() {
        switch (this.f30190a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f30191b.F();
    }

    @Override // q1.g0
    public final int S(int i4) {
        switch (this.f30190a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f30191b.S(i4);
    }

    @Override // q1.g0
    public final int c(int i4) {
        switch (this.f30190a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f30191b.c(i4);
    }

    @Override // q1.g0
    public final int m(int i4) {
        switch (this.f30190a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f30191b.m(i4);
    }

    @Override // q1.g0
    public final int r(int i4) {
        switch (this.f30190a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f30191b.r(i4);
    }
}
