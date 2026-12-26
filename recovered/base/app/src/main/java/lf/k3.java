package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ we.b f27117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27118c;

    public /* synthetic */ k3(we.b bVar, l0.t0 t0Var, int i4) {
        this.f27116a = i4;
        this.f27117b = bVar;
        this.f27118c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27116a) {
            case 0:
                this.f27118c.setValue(this.f27117b);
                break;
            default:
                this.f27118c.setValue(this.f27117b);
                break;
        }
        return vf.r.f34459a;
    }
}
