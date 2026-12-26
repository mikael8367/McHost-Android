package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m5 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r5 f24364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w.k f24366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0.a f24367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0.a f24368f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(x0.o oVar, r5 r5Var, boolean z2, w.k kVar, t0.a aVar, t0.a aVar2, int i4) {
        super(2);
        this.f24363a = oVar;
        this.f24364b = r5Var;
        this.f24365c = z2;
        this.f24366d = kVar;
        this.f24367e = aVar;
        this.f24368f = aVar2;
        this.C = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        q5.c(this.f24363a, this.f24364b, this.f24365c, this.f24366d, this.f24367e, this.f24368f, (l0.o) obj, l0.p.X(this.C | 1));
        return vf.r.f34459a;
    }
}
