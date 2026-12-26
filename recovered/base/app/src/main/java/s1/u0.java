package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.n implements kg.a {
    public final /* synthetic */ boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f31908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.n f31909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f31910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f31911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f31912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f31913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var, x0.n nVar, d dVar, long j, s sVar, boolean z2, boolean z8) {
        super(0);
        this.f31908a = w0Var;
        this.f31909b = nVar;
        this.f31910c = dVar;
        this.f31911d = j;
        this.f31912e = sVar;
        this.f31913f = z2;
        this.C = z8;
    }

    @Override // kg.a
    public final Object invoke() {
        x0.n nVarE = f.e(this.f31909b, this.f31910c.a());
        w0 w0Var = this.f31908a;
        d dVar = this.f31910c;
        long j = this.f31911d;
        s sVar = this.f31912e;
        boolean z2 = this.f31913f;
        boolean z8 = this.C;
        if (nVarE == null) {
            w0Var.I0(dVar, j, sVar, z2, z8);
        } else {
            sVar.d(nVarE, -1.0f, z8, new u0(w0Var, nVarE, dVar, j, sVar, z2, z8));
        }
        return vf.r.f34459a;
    }
}
