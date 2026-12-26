package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0.a f23928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f23929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f23930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f23931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f23933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(t0.a aVar, kg.e eVar, kg.e eVar2, a2.b0 b0Var, long j, long j10, int i4) {
        super(2);
        this.f23928a = aVar;
        this.f23929b = eVar;
        this.f23930c = eVar2;
        this.f23931d = b0Var;
        this.f23932e = j;
        this.f23933f = j10;
        this.C = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        f6.c(this.f23928a, this.f23929b, this.f23930c, this.f23931d, this.f23932e, this.f23933f, (l0.o) obj, l0.p.X(this.C | 1));
        return vf.r.f34459a;
    }
}
