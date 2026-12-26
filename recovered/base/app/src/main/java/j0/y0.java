package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24743a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f24745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.o f24746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f24747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w.k f24748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, v0 v0Var, x0 x0Var, u.n nVar, w.k kVar, t0.a aVar2, int i4) {
        super(2);
        this.f24745c = aVar;
        this.f24746d = oVar;
        this.f24747e = z2;
        this.D = m0Var;
        this.E = v0Var;
        this.F = x0Var;
        this.G = nVar;
        this.f24748f = kVar;
        this.f24744b = aVar2;
        this.C = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24743a) {
            case 0:
                ((Number) obj2).intValue();
                d1.m0 m0Var = (d1.m0) this.D;
                v0 v0Var = (v0) this.E;
                x0 x0Var = (x0) this.F;
                u.n nVar = (u.n) this.G;
                t1.n(this.f24745c, this.f24746d, this.f24747e, m0Var, v0Var, x0Var, nVar, this.f24748f, this.f24744b, (l0.o) obj, l0.p.X(this.C | 1));
                break;
            default:
                ((Number) obj2).intValue();
                kg.e eVar = (kg.e) this.D;
                kg.e eVar2 = (kg.e) this.E;
                b3 b3Var = (b3) this.F;
                x.t0 t0Var = (x.t0) this.G;
                d3.b(this.f24744b, this.f24745c, this.f24746d, eVar, eVar2, this.f24747e, b3Var, t0Var, this.f24748f, (l0.o) obj, l0.p.X(this.C | 1));
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(t0.a aVar, kg.a aVar2, x0.o oVar, kg.e eVar, kg.e eVar2, boolean z2, b3 b3Var, x.t0 t0Var, w.k kVar, int i4) {
        super(2);
        this.f24744b = aVar;
        this.f24745c = aVar2;
        this.f24746d = oVar;
        this.D = eVar;
        this.E = eVar2;
        this.f24747e = z2;
        this.F = b3Var;
        this.G = t0Var;
        this.f24748f = kVar;
        this.C = i4;
    }
}
