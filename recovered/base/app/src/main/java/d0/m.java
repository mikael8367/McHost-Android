package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f19129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f19130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19133f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, x0.o oVar, a2.b0 b0Var, int i4, boolean z2, int i10, int i11, int i12) {
        super(2);
        this.f19128a = str;
        this.f19129b = oVar;
        this.f19130c = b0Var;
        this.f19131d = i4;
        this.f19132e = z2;
        this.f19133f = i10;
        this.C = i11;
        this.D = i12;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        z0.b(this.f19128a, this.f19129b, this.f19130c, this.f19131d, this.f19132e, this.f19133f, this.C, (l0.o) obj, l0.p.X(this.D | 1));
        return vf.r.f34459a;
    }
}
