package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ long D;
    public final /* synthetic */ t0.a E;
    public final /* synthetic */ int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f24055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24059f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(x0.o oVar, kg.e eVar, kg.e eVar2, d1.m0 m0Var, long j, long j10, long j11, long j12, t0.a aVar, int i4) {
        super(2);
        this.f24054a = oVar;
        this.f24055b = eVar;
        this.f24056c = eVar2;
        this.f24057d = m0Var;
        this.f24058e = j;
        this.f24059f = j10;
        this.C = j11;
        this.D = j12;
        this.E = aVar;
        this.F = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.F | 1);
        f6.a(this.f24054a, this.f24055b, this.f24056c, this.f24057d, this.f24058e, this.f24059f, this.C, this.D, this.E, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
