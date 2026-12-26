package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z5 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(q1.q0 q0Var, int i4, q1.q0 q0Var2, int i10, int i11, q1.q0 q0Var3, int i12, int i13) {
        super(1);
        this.f24802a = q0Var;
        this.f24803b = i4;
        this.f24804c = q0Var2;
        this.f24805d = i10;
        this.f24806e = i11;
        this.f24807f = q0Var3;
        this.C = i12;
        this.D = i13;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        q1.p0 p0Var = (q1.p0) obj;
        q1.p0.g(p0Var, this.f24802a, 0, this.f24803b);
        q1.q0 q0Var = this.f24804c;
        if (q0Var != null) {
            q1.p0.g(p0Var, q0Var, this.f24805d, this.f24806e);
        }
        q1.q0 q0Var2 = this.f24807f;
        if (q0Var2 != null) {
            q1.p0.g(p0Var, q0Var2, this.C, this.D);
        }
        return vf.r.f34459a;
    }
}
