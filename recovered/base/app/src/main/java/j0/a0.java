package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23902a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f23903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f23904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f23905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.k f23906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0.a f23907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, v0 v0Var, x0 x0Var, u.n nVar, w.k kVar, t0.a aVar2, int i4, int i10) {
        super(2);
        this.f23903b = aVar;
        this.f23904c = oVar;
        this.f23905d = z2;
        this.E = m0Var;
        this.F = v0Var;
        this.G = x0Var;
        this.H = nVar;
        this.f23906e = kVar;
        this.f23907f = aVar2;
        this.C = i4;
        this.D = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f23902a) {
            case 0:
                ((Number) obj2).intValue();
                kg.e eVar = (kg.e) this.E;
                kg.e eVar2 = (kg.e) this.F;
                b3 b3Var = (b3) this.G;
                x.t0 t0Var = (x.t0) this.H;
                t1.e(this.f23907f, this.f23903b, this.f23904c, eVar, eVar2, this.f23905d, b3Var, t0Var, this.f23906e, (l0.o) obj, l0.p.X(this.C | 1), this.D);
                break;
            default:
                ((Number) obj2).intValue();
                d1.m0 m0Var = (d1.m0) this.E;
                v0 v0Var = (v0) this.F;
                x0 x0Var = (x0) this.G;
                u.n nVar = (u.n) this.H;
                t1.b(this.f23903b, this.f23904c, this.f23905d, m0Var, v0Var, x0Var, nVar, this.f23906e, this.f23907f, (l0.o) obj, l0.p.X(this.C | 1), this.D);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(t0.a aVar, kg.a aVar2, x0.o oVar, kg.e eVar, kg.e eVar2, boolean z2, b3 b3Var, x.t0 t0Var, w.k kVar, int i4, int i10) {
        super(2);
        this.f23907f = aVar;
        this.f23903b = aVar2;
        this.f23904c = oVar;
        this.E = eVar;
        this.F = eVar2;
        this.f23905d = z2;
        this.G = b3Var;
        this.H = t0Var;
        this.f23906e = kVar;
        this.C = i4;
        this.D = i10;
    }
}
