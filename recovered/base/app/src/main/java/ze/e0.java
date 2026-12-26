package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37293b;

    public /* synthetic */ e0(l0.t0 t0Var, int i4) {
        this.f37292a = i4;
        this.f37293b = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f37292a) {
            case 0:
                this.f37293b.setValue(Boolean.TRUE);
                break;
            case 1:
                this.f37293b.setValue(Boolean.FALSE);
                break;
            case 2:
                this.f37293b.setValue(null);
                break;
            case 3:
                this.f37293b.setValue(Boolean.TRUE);
                break;
            case 4:
                this.f37293b.setValue(Boolean.FALSE);
                break;
            default:
                this.f37293b.setValue(Boolean.FALSE);
                break;
        }
        return vf.r.f34459a;
    }
}
