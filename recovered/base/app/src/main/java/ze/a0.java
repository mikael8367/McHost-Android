package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg.d f37243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f37245d;

    public /* synthetic */ a0(int i4, l0.t0 t0Var, u uVar, zg.d dVar) {
        this.f37242a = i4;
        this.f37243b = dVar;
        this.f37244c = t0Var;
        this.f37245d = uVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f37242a) {
            case 0:
                ug.e0.D(this.f37243b, null, null, new g0(this.f37245d, null, 4), 3);
                this.f37244c.setValue(Boolean.FALSE);
                break;
            case 1:
                l0.t0 t0Var = this.f37244c;
                t0Var.setValue(null);
                ug.e0.D(this.f37243b, null, null, new qf.q0((String) t0Var.getValue(), this.f37245d, null, 27), 3);
                break;
            default:
                this.f37244c.setValue(Boolean.FALSE);
                ug.e0.D(this.f37243b, null, null, new g0(this.f37245d, null, 3), 3);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a0(zg.d dVar, u uVar, l0.t0 t0Var) {
        this.f37242a = 0;
        this.f37243b = dVar;
        this.f37245d = uVar;
        this.f37244c = t0Var;
    }
}
