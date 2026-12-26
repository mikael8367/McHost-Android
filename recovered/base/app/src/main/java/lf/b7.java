package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b7 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ vf.a H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26747a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f26748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f26749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f26750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f26752f;

    public /* synthetic */ b7(String str, String str2, h1.f fVar, String str3, kg.a aVar, kg.a aVar2, String str4, x0.o oVar, boolean z2, int i4, int i10) {
        this.C = str;
        this.D = str2;
        this.G = fVar;
        this.E = str3;
        this.f26748b = aVar;
        this.H = aVar2;
        this.F = str4;
        this.f26749c = oVar;
        this.f26750d = z2;
        this.f26751e = i4;
        this.f26752f = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26747a) {
            case 0:
                ((Integer) obj2).getClass();
                x6.i((String) this.C, (String) this.D, (h1.f) this.G, (String) this.E, this.f26748b, (kg.a) this.H, (String) this.F, this.f26749c, this.f26750d, (l0.o) obj, l0.p.X(this.f26751e | 1), this.f26752f);
                break;
            default:
                ((Integer) obj2).getClass();
                of.f0.j(this.f26748b, this.f26749c, this.f26750d, (d1.m0) this.C, (j0.m0) this.D, (u.n) this.E, (x.t0) this.F, (w.k) this.G, (kg.f) this.H, (l0.o) obj, l0.p.X(this.f26751e | 1), this.f26752f);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ b7(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, j0.m0 m0Var2, u.n nVar, x.t0 t0Var, w.k kVar, kg.f fVar, int i4, int i10) {
        this.f26748b = aVar;
        this.f26749c = oVar;
        this.f26750d = z2;
        this.C = m0Var;
        this.D = m0Var2;
        this.E = nVar;
        this.F = t0Var;
        this.G = kVar;
        this.H = fVar;
        this.f26751e = i4;
        this.f26752f = i10;
    }
}
