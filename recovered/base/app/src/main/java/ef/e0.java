package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f20943b;

    public /* synthetic */ e0(z1 z1Var, int i4) {
        this.f20942a = i4;
        this.f20943b = z1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        Object value;
        switch (this.f20942a) {
            case 0:
                this.f20943b.g();
                break;
            case 1:
                xg.h1 h1Var = this.f20943b.f21226f;
                do {
                    value = h1Var.getValue();
                } while (!h1Var.i(value, q1.a((q1) value, false, false, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 507903)));
                return vf.r.f34459a;
            default:
                this.f20943b.g();
                break;
        }
        return vf.r.f34459a;
    }
}
