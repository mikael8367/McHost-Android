package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s3 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ float D;
    public final /* synthetic */ long E;
    public final /* synthetic */ kg.e F;
    public final /* synthetic */ x.h1 G;
    public final /* synthetic */ i3 H;
    public final /* synthetic */ t0.a I;
    public final /* synthetic */ int J;
    public final /* synthetic */ int K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.a f24546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f5 f24548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(kg.a aVar, x0.o oVar, f5 f5Var, float f10, d1.m0 m0Var, long j, long j10, float f11, long j11, kg.e eVar, x.h1 h1Var, i3 i3Var, t0.a aVar2, int i4, int i10) {
        super(2);
        this.f24546a = aVar;
        this.f24547b = oVar;
        this.f24548c = f5Var;
        this.f24549d = f10;
        this.f24550e = m0Var;
        this.f24551f = j;
        this.C = j10;
        this.D = f11;
        this.E = j11;
        this.F = eVar;
        this.G = h1Var;
        this.H = i3Var;
        this.I = aVar2;
        this.J = i4;
        this.K = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.J | 1);
        int i4 = this.K;
        t1.k(this.f24546a, this.f24547b, this.f24548c, this.f24549d, this.f24550e, this.f24551f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, (l0.o) obj, iX, i4);
        return vf.r.f34459a;
    }
}
