package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f31839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f31840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31841c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var, b1 b1Var, long j) {
        super(0);
        this.f31839a = m0Var;
        this.f31840b = b1Var;
        this.f31841c = j;
    }

    @Override // kg.a
    public final Object invoke() {
        p0 p0VarC0;
        m0 m0Var = this.f31839a;
        q1.p0 placementScope = null;
        if (f.x(m0Var.f31859a)) {
            w0 w0Var = m0Var.a().G;
            if (w0Var != null) {
                placementScope = w0Var.D;
            }
        } else {
            w0 w0Var2 = m0Var.a().G;
            if (w0Var2 != null && (p0VarC0 = w0Var2.C0()) != null) {
                placementScope = p0VarC0.D;
            }
        }
        if (placementScope == null) {
            placementScope = ((t1.s) this.f31840b).getPlacementScope();
        }
        p0 p0VarC1 = m0Var.a().C0();
        kotlin.jvm.internal.m.c(p0VarC1);
        q1.p0.f(placementScope, p0VarC1, this.f31841c);
        return vf.r.f34459a;
    }
}
