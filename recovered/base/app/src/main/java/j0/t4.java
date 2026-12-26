package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ long D;
    public final /* synthetic */ x.h1 E;
    public final /* synthetic */ t0.a F;
    public final /* synthetic */ int G;
    public final /* synthetic */ int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f24590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24591f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(x0.o oVar, t0.a aVar, kg.e eVar, kg.e eVar2, kg.e eVar3, int i4, long j, long j10, x.h1 h1Var, t0.a aVar2, int i10, int i11) {
        super(2);
        this.f24586a = oVar;
        this.f24587b = aVar;
        this.f24588c = eVar;
        this.f24589d = eVar2;
        this.f24590e = eVar3;
        this.f24591f = i4;
        this.C = j;
        this.D = j10;
        this.E = h1Var;
        this.F = aVar2;
        this.G = i10;
        this.H = i11;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.G | 1);
        int i4 = this.H;
        v4.b(this.f24586a, this.f24587b, this.f24588c, this.f24589d, this.f24590e, this.f24591f, this.C, this.D, this.E, this.F, (l0.o) obj, iX, i4);
        return vf.r.f34459a;
    }
}
