package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27440d;

    public /* synthetic */ q1(String str, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f27437a = i4;
        this.f27438b = str;
        this.f27439c = t0Var;
        this.f27440d = t0Var2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27437a) {
            case 0:
                this.f27439c.setValue(this.f27438b);
                u2.h(this.f27440d);
                break;
            case 1:
                this.f27439c.setValue(this.f27438b);
                this.f27440d.setValue(Boolean.FALSE);
                break;
            default:
                this.f27439c.setValue(this.f27438b);
                this.f27440d.setValue(Boolean.FALSE);
                break;
        }
        return vf.r.f34459a;
    }
}
