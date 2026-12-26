package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ float C;
    public final /* synthetic */ float D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f23917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f23918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w.k f23920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f23921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f23922f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(c4 c4Var, boolean z2, boolean z8, w.k kVar, m6 m6Var, d1.m0 m0Var, float f10, float f11, int i4, int i10) {
        super(2);
        this.f23917a = c4Var;
        this.f23918b = z2;
        this.f23919c = z8;
        this.f23920d = kVar;
        this.f23921e = m6Var;
        this.f23922f = m0Var;
        this.C = f10;
        this.D = f11;
        this.E = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iX = l0.p.X(12582913);
        int i4 = this.E;
        this.f23917a.a(this.f23918b, this.f23919c, this.f23920d, this.f23921e, this.f23922f, this.C, this.D, (l0.o) obj, iX, i4);
        return vf.r.f34459a;
    }
}
