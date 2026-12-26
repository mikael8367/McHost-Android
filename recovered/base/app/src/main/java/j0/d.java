package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ float D;
    public final /* synthetic */ long E;
    public final /* synthetic */ long F;
    public final /* synthetic */ long G;
    public final /* synthetic */ long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0.a f24021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f24025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24026f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(t0.a aVar, x0.o oVar, kg.e eVar, kg.e eVar2, kg.e eVar3, d1.m0 m0Var, long j, float f10, long j10, long j11, long j12, long j13, int i4) {
        super(2);
        this.f24021a = aVar;
        this.f24022b = oVar;
        this.f24023c = eVar;
        this.f24024d = eVar2;
        this.f24025e = eVar3;
        this.f24026f = m0Var;
        this.C = j;
        this.D = f10;
        this.E = j10;
        this.F = j11;
        this.G = j12;
        this.H = j13;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iX = l0.p.X(7);
        f.a(this.f24021a, this.f24022b, this.f24023c, this.f24024d, this.f24025e, this.f24026f, this.C, this.D, this.E, this.F, this.G, this.H, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
