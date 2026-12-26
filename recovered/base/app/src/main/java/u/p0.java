package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ d1.m C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1.b f33153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f33155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.g f33156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1.j f33157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f33158f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(g1.b bVar, String str, x0.o oVar, x0.g gVar, q1.j jVar, float f10, d1.m mVar, int i4, int i10) {
        super(2);
        this.f33153a = bVar;
        this.f33154b = str;
        this.f33155c = oVar;
        this.f33156d = gVar;
        this.f33157e = jVar;
        this.f33158f = f10;
        this.C = mVar;
        this.D = i4;
        this.E = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        f9.f.b(this.f33153a, this.f33154b, this.f33155c, this.f33156d, this.f33157e, this.f33158f, this.C, (l0.o) obj, l0.p.X(this.D | 1), this.E);
        return vf.r.f34459a;
    }
}
