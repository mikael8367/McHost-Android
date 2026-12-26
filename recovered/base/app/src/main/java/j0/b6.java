package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b6 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f23961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f23962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f23963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f23964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f23966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(kg.e eVar, t0.a aVar, kg.e eVar2, a2.b0 b0Var, long j, long j10) {
        super(2);
        this.f23961a = eVar;
        this.f23962b = aVar;
        this.f23963c = eVar2;
        this.f23964d = b0Var;
        this.f23965e = j;
        this.f23966f = j10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            kg.e eVar = this.f23961a;
            t0.a aVar = this.f23962b;
            if (eVar == null) {
                oVar.W(-2104362406);
                f6.c(aVar, null, this.f23963c, this.f23964d, this.f23965e, this.f23966f, oVar, 48);
                oVar.s(false);
            } else {
                oVar.W(-2104361812);
                f6.c(aVar, this.f23961a, this.f23963c, this.f23964d, this.f23965e, this.f23966f, oVar, 0);
                oVar.s(false);
            }
        }
        return vf.r.f34459a;
    }
}
