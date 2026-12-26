package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ long D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v5 f24086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24091f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(v5 v5Var, x0.o oVar, d1.m0 m0Var, long j, long j10, long j11, long j12, long j13, int i4) {
        super(2);
        this.f24086a = v5Var;
        this.f24087b = oVar;
        this.f24088c = m0Var;
        this.f24089d = j;
        this.f24090e = j10;
        this.f24091f = j11;
        this.C = j12;
        this.D = j13;
        this.E = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.E | 1);
        f6.b(this.f24086a, this.f24087b, this.f24088c, this.f24089d, this.f24090e, this.f24091f, this.C, this.D, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
