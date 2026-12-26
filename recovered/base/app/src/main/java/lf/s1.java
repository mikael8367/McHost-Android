package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.x0 f27509b;

    public /* synthetic */ s1(l0.x0 x0Var, int i4) {
        this.f27508a = i4;
        this.f27509b = x0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27508a) {
            case 0:
                l0.x0 x0Var = this.f27509b;
                x0Var.i(x0Var.h() + 1);
                break;
            default:
                l0.x0 x0Var2 = this.f27509b;
                x0Var2.i(x0Var2.h() + 1);
                break;
        }
        return vf.r.f34459a;
    }
}
