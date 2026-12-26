package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j5 f24657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2 f24658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t6 f24661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f24662f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(j5 j5Var, n2 n2Var, long j, long j10, t6 t6Var, boolean z2, t0.a aVar, int i4) {
        super(2);
        this.f24657a = j5Var;
        this.f24658b = n2Var;
        this.f24659c = j;
        this.f24660d = j10;
        this.f24661e = t6Var;
        this.f24662f = z2;
        this.C = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(1769473);
        this.f24657a.a(this.f24658b, this.f24659c, this.f24660d, this.f24661e, this.f24662f, this.C, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
