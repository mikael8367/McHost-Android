package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f33077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33078c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i10, q1.q0 q0Var) {
        super(1);
        this.f33076a = i10;
        this.f33077b = q0Var;
        this.f33078c = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f33076a) {
            case 0:
                q1.p0 p0Var = (q1.p0) obj;
                int i4 = (-this.f33078c) / 2;
                q1.q0 q0Var = this.f33077b;
                q1.p0.j(p0Var, q0Var, i4 - ((q0Var.f30208a - q0Var.a0()) / 2), i4 - ((q0Var.f30209b - q0Var.X()) / 2), null, 12);
                break;
            default:
                int i10 = this.f33078c / 2;
                q1.p0.d((q1.p0) obj, this.f33077b, i10, i10);
                break;
        }
        return vf.r.f34459a;
    }
}
