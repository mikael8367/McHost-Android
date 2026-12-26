package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ float C;
    public final /* synthetic */ x.t0 D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0.a f24033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f24034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24038f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(t0.a aVar, a2.b0 b0Var, long j, kg.e eVar, long j10, long j11, float f10, x.t0 t0Var, int i4) {
        super(2);
        this.f24033a = aVar;
        this.f24034b = b0Var;
        this.f24035c = j;
        this.f24036d = eVar;
        this.f24037e = j10;
        this.f24038f = j11;
        this.C = f10;
        this.D = t0Var;
        this.E = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        h1.c(this.f24033a, this.f24034b, this.f24035c, this.f24036d, this.f24037e, this.f24038f, this.C, this.D, (l0.o) obj, l0.p.X(this.E | 1));
        return vf.r.f34459a;
    }
}
