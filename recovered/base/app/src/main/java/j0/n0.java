package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x.u0 f24398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x.u0 f24399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24400c = 58;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f24401d = 40;

    static {
        float f10 = 24;
        float f11 = 8;
        f24398a = new x.u0(f10, f11, f10, f11);
        float f12 = 12;
        f24399b = new x.u0(f12, f11, f12, f11);
        int i4 = k0.k.f25299a;
    }

    public static m0 a(long j, long j10, long j11, long j12, l0.o oVar, int i4) {
        oVar.W(-339300779);
        if ((i4 & 2) != 0) {
            j10 = d1.u.f19349g;
        }
        m0 m0VarA = b((i1) oVar.l(k1.f24278a)).a(j, j10, (i4 & 4) != 0 ? d1.u.f19349g : j11, (i4 & 8) != 0 ? d1.u.f19349g : j12);
        oVar.s(false);
        return m0VarA;
    }

    public static m0 b(i1 i1Var) {
        m0 m0Var = i1Var.K;
        if (m0Var != null) {
            return m0Var;
        }
        int i4 = k0.k.f25299a;
        m0 m0Var2 = new m0(k1.c(i1Var, 26), k1.c(i1Var, k0.k.f25301c), d1.u.c(0.12f, k1.c(i1Var, k0.k.f25299a)), d1.u.c(0.38f, k1.c(i1Var, k0.k.f25300b)));
        i1Var.K = m0Var2;
        return m0Var2;
    }

    public static m0 c(i1 i1Var) {
        m0 m0Var = i1Var.L;
        if (m0Var != null) {
            return m0Var;
        }
        long j = d1.u.f19348f;
        float f10 = k0.s.f25357a;
        m0 m0Var2 = new m0(j, k1.c(i1Var, 26), j, d1.u.c(0.38f, k1.c(i1Var, 18)));
        i1Var.L = m0Var2;
        return m0Var2;
    }

    public static m0 d(i1 i1Var) {
        m0 m0Var = i1Var.M;
        if (m0Var != null) {
            return m0Var;
        }
        long j = d1.u.f19348f;
        m0 m0Var2 = new m0(j, k1.c(i1Var, 26), j, d1.u.c(0.38f, k1.c(i1Var, 18)));
        i1Var.M = m0Var2;
        return m0Var2;
    }

    public static m0 e(long j, long j10, l0.o oVar, int i4) throws Throwable {
        oVar.W(-1778526249);
        if ((i4 & 1) != 0) {
            j = d1.u.f19349g;
        }
        long j11 = j;
        if ((i4 & 2) != 0) {
            j10 = d1.u.f19349g;
        }
        long j12 = d1.u.f19349g;
        m0 m0VarA = c((i1) oVar.l(k1.f24278a)).a(j11, j10, j12, j12);
        oVar.s(false);
        return m0VarA;
    }
}
