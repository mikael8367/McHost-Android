package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x.t f31749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f31750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f31751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f31752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f31753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f31754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x.t tVar, boolean z2, x0.o oVar, c0 c0Var, d0 d0Var, String str, t0.a aVar, int i4, int i10) {
        super(2);
        this.f31749a = tVar;
        this.f31750b = z2;
        this.f31751c = oVar;
        this.f31752d = c0Var;
        this.f31753e = d0Var;
        this.f31754f = str;
        this.C = aVar;
        this.D = i4;
        this.E = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.a.b(this.f31749a, this.f31750b, this.f31751c, this.f31752d, this.f31753e, this.f31754f, this.C, (l0.o) obj, l0.p.X(this.D | 1), this.E);
        return vf.r.f34459a;
    }
}
