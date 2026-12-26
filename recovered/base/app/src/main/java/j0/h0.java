package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ a2.b0 C;
    public final /* synthetic */ x.g D;
    public final /* synthetic */ x.e E;
    public final /* synthetic */ t0.a F;
    public final /* synthetic */ t0.a G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f24169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0.a f24173f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(x0.o oVar, float f10, long j, long j10, long j11, t0.a aVar, a2.b0 b0Var, x.g gVar, x.e eVar, t0.a aVar2, t0.a aVar3, int i4, int i10) {
        super(2);
        this.f24168a = oVar;
        this.f24169b = f10;
        this.f24170c = j;
        this.f24171d = j10;
        this.f24172e = j11;
        this.f24173f = aVar;
        this.C = b0Var;
        this.D = gVar;
        this.E = eVar;
        this.F = aVar2;
        this.G = aVar3;
        this.H = i4;
        this.I = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.H | 1);
        int iX2 = l0.p.X(this.I);
        i0.d(this.f24168a, this.f24169b, this.f24170c, this.f24171d, this.f24172e, this.f24173f, this.C, this.D, this.E, this.F, this.G, (l0.o) obj, iX, iX2);
        return vf.r.f34459a;
    }
}
