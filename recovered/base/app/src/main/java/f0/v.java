package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f21457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f21460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(q qVar, int i4, int i10, m0 m0Var, vf.d dVar) {
        super(0);
        this.f21457a = qVar;
        this.f21458b = i4;
        this.f21459c = i10;
        this.f21460d = m0Var;
        this.f21461e = dVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    @Override // kg.a
    public final Object invoke() {
        int iIntValue = ((Number) this.f21461e.getValue()).intValue();
        m0 m0Var = this.f21460d;
        boolean zA = m0Var.a();
        boolean z2 = m0Var.i() == 1;
        q qVar = this.f21457a;
        a2.y yVar = qVar.f21429f;
        int i4 = this.f21458b;
        long jP = yVar.p(i4);
        a2.y yVar2 = qVar.f21429f;
        int i10 = a2.a0.f51c;
        int iK = (int) (jP >> 32);
        int iG = yVar2.g(iK);
        int i11 = yVar2.f156b.f95f;
        if (iG != iIntValue) {
            iK = iIntValue >= i11 ? yVar2.k(i11 - 1) : yVar2.k(iIntValue);
        }
        int iF = (int) (jP & 4294967295L);
        if (yVar2.g(iF) != iIntValue) {
            iF = iIntValue >= i11 ? yVar2.f(i11 - 1, false) : yVar2.f(iIntValue, false);
        }
        int i12 = this.f21459c;
        if (iK == i12) {
            return qVar.a(iF);
        }
        if (iF == i12) {
            return qVar.a(iK);
        }
        if (!(zA ^ z2) ? i4 >= iK : i4 > iF) {
            iK = iF;
        }
        return qVar.a(iK);
    }
}
