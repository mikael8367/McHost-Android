package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f27689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27690d;

    public /* synthetic */ w2(String str, kg.a aVar, l0.t0 t0Var, int i4) {
        this.f27687a = i4;
        this.f27688b = str;
        this.f27689c = aVar;
        this.f27690d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27687a) {
            case 0:
                if (this.f27688b != null) {
                    this.f27690d.setValue(null);
                } else {
                    this.f27689c.invoke();
                }
                break;
            default:
                if (this.f27688b != null) {
                    this.f27690d.setValue(null);
                } else {
                    this.f27689c.invoke();
                }
                break;
        }
        return vf.r.f34459a;
    }
}
