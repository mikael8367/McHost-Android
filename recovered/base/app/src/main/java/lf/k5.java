package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.g f27123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27124c;

    public /* synthetic */ k5(xe.g gVar, l0.t0 t0Var, int i4) {
        this.f27122a = i4;
        this.f27123b = gVar;
        this.f27124c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27122a) {
            case 0:
                this.f27124c.setValue(this.f27123b);
                break;
            case 1:
                this.f27124c.setValue(this.f27123b);
                break;
            case 2:
                this.f27124c.setValue(this.f27123b);
                break;
            default:
                this.f27124c.setValue(this.f27123b.f35954a);
                break;
        }
        return vf.r.f34459a;
    }
}
