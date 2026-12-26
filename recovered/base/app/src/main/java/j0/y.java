package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f24739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u.n1 f24741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2.y f24742f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z2, kg.a aVar, x0.o oVar, long j, u.n1 n1Var, q2.y yVar, t0.a aVar2, int i4, int i10) {
        super(2);
        this.f24737a = z2;
        this.f24738b = aVar;
        this.f24739c = oVar;
        this.f24740d = j;
        this.f24741e = n1Var;
        this.f24742f = yVar;
        this.C = aVar2;
        this.D = i4;
        this.E = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        t1.d(this.f24737a, this.f24738b, this.f24739c, this.f24740d, this.f24741e, this.f24742f, this.C, (l0.o) obj, l0.p.X(this.D | 1), this.E);
        return vf.r.f34459a;
    }
}
