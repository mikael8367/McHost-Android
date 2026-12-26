package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f21486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f21489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(x0.o oVar, kg.e eVar, int i4, int i10, int i11) {
        super(2);
        this.f21485a = i11;
        this.f21486b = oVar;
        this.f21489e = eVar;
        this.f21487c = i4;
        this.f21488d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f21485a;
        l0.o oVar = (l0.o) obj;
        ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                y0.c(this.f21486b, (t0.a) this.f21489e, oVar, l0.p.X(this.f21487c | 1), this.f21488d);
                break;
            default:
                q1.v0.c(this.f21486b, this.f21489e, oVar, l0.p.X(this.f21487c | 1), this.f21488d);
                break;
        }
        return vf.r.f34459a;
    }
}
