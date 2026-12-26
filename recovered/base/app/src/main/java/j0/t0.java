package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ u.n C;
    public final /* synthetic */ x.t0 D;
    public final /* synthetic */ w.k E;
    public final /* synthetic */ kg.f F;
    public final /* synthetic */ int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24569a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f24571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f24574f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, m0 m0Var2, t1 t1Var, u.n nVar, x.t0 t0Var, w.k kVar, kg.f fVar, int i4) {
        super(2);
        this.f24570b = aVar;
        this.f24571c = oVar;
        this.f24572d = z2;
        this.f24573e = m0Var;
        this.f24574f = m0Var2;
        this.C = nVar;
        this.D = t0Var;
        this.E = kVar;
        this.F = fVar;
        this.G = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f24569a;
        l0.o oVar = (l0.o) obj;
        ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                t1.a(this.f24570b, this.f24571c, this.f24572d, this.f24573e, this.f24574f, null, this.C, this.D, this.E, this.F, oVar, l0.p.X(this.G | 1));
                break;
            default:
                t1.m(this.f24570b, this.f24571c, this.f24572d, this.f24573e, this.f24574f, this.C, this.D, this.E, this.F, oVar, l0.p.X(this.G | 1));
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, m0 m0Var2, u.n nVar, x.t0 t0Var, w.k kVar, kg.f fVar, int i4) {
        super(2);
        this.f24570b = aVar;
        this.f24571c = oVar;
        this.f24572d = z2;
        this.f24573e = m0Var;
        this.f24574f = m0Var2;
        this.C = nVar;
        this.D = t0Var;
        this.E = kVar;
        this.F = fVar;
        this.G = i4;
    }
}
