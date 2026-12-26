package y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.t f36302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(z.t tVar, long j, int i4, int i10) {
        super(3);
        this.f36302a = tVar;
        this.f36303b = j;
        this.f36304c = i4;
        this.f36305d = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int i4 = iIntValue + this.f36304c;
        long j = this.f36303b;
        int iN = cf.v.n(i4, j);
        int iM = cf.v.m(iIntValue2 + this.f36305d, j);
        return this.f36302a.f36863b.E(iN, iM, wf.u.f35061a, (kg.c) obj3);
    }
}
