package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ long D;
    public final /* synthetic */ long E;
    public final /* synthetic */ kg.e F;
    public final /* synthetic */ t0.a G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f24598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f24599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f24603f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(kg.e eVar, kg.e eVar2, kg.e eVar3, d1.m0 m0Var, long j, float f10, long j10, long j11, long j12, kg.e eVar4, t0.a aVar) {
        super(2);
        this.f24598a = eVar;
        this.f24599b = eVar2;
        this.f24600c = eVar3;
        this.f24601d = m0Var;
        this.f24602e = j;
        this.f24603f = f10;
        this.C = j10;
        this.D = j11;
        this.E = j12;
        this.F = eVar4;
        this.G = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            t0.a aVarB = t0.f.b(oVar, -3244296, new t(this.F, this.G, 1));
            float f10 = k0.d.f25255a;
            f.a(aVarB, null, this.f24598a, this.f24599b, this.f24600c, this.f24601d, this.f24602e, this.f24603f, k1.d(26, oVar), this.C, this.D, this.E, oVar, 6);
        }
        return vf.r.f34459a;
    }
}
