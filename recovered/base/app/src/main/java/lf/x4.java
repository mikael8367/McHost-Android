package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x4 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27755a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1.y0 f27756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27757c;

    public /* synthetic */ x4(String str, t1.y0 y0Var) {
        this.f27757c = str;
        this.f27756b = y0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27755a) {
            case 0:
                String str = this.f27757c;
                if (str != null) {
                    ((t1.h) this.f27756b).a(new a2.g(6, str, null));
                }
                break;
            default:
                ((t1.h) this.f27756b).a(new a2.g(6, this.f27757c, null));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ x4(t1.y0 y0Var, String str) {
        this.f27756b = y0Var;
        this.f27757c = str;
    }
}
