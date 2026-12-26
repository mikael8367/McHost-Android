package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f31697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f31698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f31699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.g f31700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f31702f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Integer num, x0.o oVar, kg.c cVar, x0.g gVar, String str, kg.c cVar2, t0.a aVar, int i4) {
        super(2);
        this.f31697a = num;
        this.f31698b = oVar;
        this.f31699c = cVar;
        this.f31700d = gVar;
        this.f31701e = str;
        this.f31702f = cVar2;
        this.C = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(1572865);
        we.c.a(this.f31697a, this.f31698b, this.f31699c, this.f31700d, this.f31701e, this.f31702f, this.C, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
