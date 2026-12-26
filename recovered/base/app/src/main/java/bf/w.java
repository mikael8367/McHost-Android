package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2774d;

    public /* synthetic */ w(l0 l0Var, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f2771a = i4;
        this.f2772b = l0Var;
        this.f2773c = t0Var;
        this.f2774d = t0Var2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2771a) {
            case 0:
                this.f2772b.f2537e.j(null);
                this.f2773c.setValue(Boolean.FALSE);
                this.f2774d.setValue("");
                break;
            case 1:
                l0 l0Var = this.f2772b;
                l0Var.a(new af.m3(l0Var, null, 1));
                this.f2773c.setValue(Boolean.FALSE);
                this.f2774d.setValue("");
                break;
            default:
                this.f2773c.setValue(Boolean.FALSE);
                this.f2774d.setValue("");
                this.f2772b.f2539g.j(null);
                break;
        }
        return vf.r.f34459a;
    }
}
