package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ e2 C;
    public final /* synthetic */ w.k D;
    public final /* synthetic */ t0.a E;
    public final /* synthetic */ int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f24228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2(kg.a aVar, x0.o oVar, d1.m0 m0Var, long j, long j10, e2 e2Var, w.k kVar, t0.a aVar2, int i4, int i10) {
        super(2);
        this.f24226a = i10;
        this.f24227b = aVar;
        this.f24228c = oVar;
        this.f24229d = m0Var;
        this.f24230e = j;
        this.f24231f = j10;
        this.C = e2Var;
        this.D = kVar;
        this.E = aVar2;
        this.F = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24226a) {
            case 0:
                ((Number) obj2).intValue();
                j2.a(this.f24227b, this.f24228c, this.f24229d, this.f24230e, this.f24231f, this.C, this.D, this.E, (l0.o) obj, l0.p.X(this.F | 1));
                break;
            default:
                ((Number) obj2).intValue();
                j2.b(this.f24227b, this.f24228c, this.f24229d, this.f24230e, this.f24231f, this.C, this.D, this.E, (l0.o) obj, l0.p.X(this.F | 1));
                break;
        }
        return vf.r.f34459a;
    }
}
