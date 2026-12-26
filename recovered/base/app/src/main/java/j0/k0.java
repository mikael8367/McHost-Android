package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f24272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f24274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24277f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, x0.o oVar, float f10, float f11, d1.m0 m0Var, long j, int i4) {
        super(2);
        this.f24272a = l0Var;
        this.f24273b = oVar;
        this.f24274c = f10;
        this.f24275d = f11;
        this.f24276e = m0Var;
        this.f24277f = j;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(196609);
        this.f24272a.a(this.f24273b, this.f24274c, this.f24275d, this.f24276e, this.f24277f, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
