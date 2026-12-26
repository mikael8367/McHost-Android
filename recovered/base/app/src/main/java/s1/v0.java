package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.n implements kg.a {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ float E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f31918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.n f31919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f31920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f31921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f31922f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(w0 w0Var, x0.n nVar, d dVar, long j, s sVar, boolean z2, boolean z8, float f10, int i4) {
        super(0);
        this.f31917a = i4;
        this.f31918b = w0Var;
        this.f31919c = nVar;
        this.f31920d = dVar;
        this.f31921e = j;
        this.f31922f = sVar;
        this.C = z2;
        this.D = z8;
        this.E = f10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31917a) {
            case 0:
                x0.n nVarE = f.e(this.f31919c, this.f31920d.a());
                w0 w0Var = this.f31918b;
                d dVar = this.f31920d;
                long j = this.f31921e;
                s sVar = this.f31922f;
                boolean z2 = this.C;
                boolean z8 = this.D;
                if (nVarE == null) {
                    w0Var.I0(dVar, j, sVar, z2, z8);
                } else {
                    float f10 = this.E;
                    sVar.d(nVarE, f10, z8, new v0(w0Var, nVarE, dVar, j, sVar, z2, z8, f10, 0));
                }
                break;
            default:
                this.f31918b.S0(f.e(this.f31919c, this.f31920d.a()), this.f31920d, this.f31921e, this.f31922f, this.C, this.D, this.E);
                break;
        }
        return vf.r.f34459a;
    }
}
