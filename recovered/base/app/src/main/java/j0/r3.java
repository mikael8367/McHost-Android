package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r3 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ d1.m0 C;
    public final /* synthetic */ long D;
    public final /* synthetic */ long E;
    public final /* synthetic */ float F;
    public final /* synthetic */ kg.e G;
    public final /* synthetic */ zg.d H;
    public final /* synthetic */ t0.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f24514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f5 f24516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.o f24517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f24518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f24519f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(long j, kg.a aVar, f5 f5Var, x0.o oVar, float f10, kg.c cVar, d1.m0 m0Var, long j10, long j11, float f11, kg.e eVar, zg.d dVar, t0.a aVar2) {
        super(2);
        this.f24514a = j;
        this.f24515b = aVar;
        this.f24516c = f5Var;
        this.f24517d = oVar;
        this.f24518e = f10;
        this.f24519f = cVar;
        this.C = m0Var;
        this.D = j10;
        this.E = j11;
        this.F = f11;
        this.G = eVar;
        this.H = dVar;
        this.I = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            ea.z.a(androidx.compose.foundation.layout.c.d(1.0f), null, t0.f.b(oVar, 2008499679, new q3(this.f24514a, this.f24515b, this.f24516c, this.f24517d, this.f24518e, this.f24519f, this.C, this.D, this.E, this.F, this.G, this.H, this.I)), oVar, 3078, 6);
        }
        return vf.r.f34459a;
    }
}
