package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ kg.e C;
    public final /* synthetic */ d1.m0 D;
    public final /* synthetic */ x4 E;
    public final /* synthetic */ y4 F;
    public final /* synthetic */ u.n G;
    public final /* synthetic */ float H;
    public final /* synthetic */ x.t0 I;
    public final /* synthetic */ w.k J;
    public final /* synthetic */ int K;
    public final /* synthetic */ int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f24141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0.a f24143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f24144f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(boolean z2, x0.o oVar, kg.a aVar, boolean z8, t0.a aVar2, a2.b0 b0Var, kg.e eVar, d1.m0 m0Var, x4 x4Var, y4 y4Var, u.n nVar, float f10, x.t0 t0Var, w.k kVar, int i4, int i10) {
        super(2);
        this.f24139a = z2;
        this.f24140b = oVar;
        this.f24141c = aVar;
        this.f24142d = z8;
        this.f24143e = aVar2;
        this.f24144f = b0Var;
        this.C = eVar;
        this.D = m0Var;
        this.E = x4Var;
        this.F = y4Var;
        this.G = nVar;
        this.H = f10;
        this.I = t0Var;
        this.J = kVar;
        this.K = i4;
        this.L = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.K | 1);
        int iX2 = l0.p.X(this.L);
        h1.b(this.f24139a, this.f24140b, this.f24141c, this.f24142d, this.f24143e, this.f24144f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, (l0.o) obj, iX, iX2);
        return vf.r.f34459a;
    }
}
