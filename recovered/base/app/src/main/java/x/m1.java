package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f35223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f35225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1.j0 f35227e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, int i4, q1.q0 q0Var, int i10, q1.j0 j0Var) {
        super(1);
        this.f35223a = n1Var;
        this.f35224b = i4;
        this.f35225c = q0Var;
        this.f35226d = i10;
        this.f35227e = j0Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kg.e, kotlin.jvm.internal.n] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        ?? r7 = this.f35223a.K;
        q1.q0 q0Var = this.f35225c;
        q1.p0.f((q1.p0) obj, q0Var, ((m2.i) r7.invoke(new m2.k(cf.e1.a(this.f35224b - q0Var.f30208a, this.f35226d - q0Var.f30209b)), this.f35227e.getLayoutDirection())).f28112a);
        return vf.r.f34459a;
    }
}
