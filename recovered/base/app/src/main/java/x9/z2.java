package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z2 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3 f35873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z2(c3 c3Var, j1 j1Var, int i4) {
        super(j1Var);
        this.f35872e = i4;
        this.f35873f = c3Var;
    }

    @Override // x9.n
    public final void a() {
        switch (this.f35872e) {
            case 0:
                c3 c3Var = this.f35873f;
                c3Var.x();
                if (c3Var.Q()) {
                    t0 t0Var = ((j1) c3Var.f20791a).f35599f;
                    j1.l(t0Var);
                    t0Var.J.e("Inactivity, disconnecting from the service");
                    c3Var.G();
                    break;
                }
                break;
            default:
                t0 t0Var2 = ((j1) this.f35873f.f20791a).f35599f;
                j1.l(t0Var2);
                t0Var2.E.e("Tasks have been queued for a long time");
                break;
        }
    }
}
