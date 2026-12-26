package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.z f26992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26993c;

    public /* synthetic */ h1(gf.z zVar, l0.t0 t0Var, int i4) {
        this.f26991a = i4;
        this.f26992b = zVar;
        this.f26993c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26991a) {
            case 0:
                String str = ((gf.j) this.f26993c.getValue()).f22499l;
                kotlin.jvm.internal.m.c(str);
                this.f26992b.j(str);
                break;
            default:
                x.y0(this.f26993c, false);
                xg.h1 h1Var = this.f26992b.f22881r;
                Boolean bool = Boolean.FALSE;
                h1Var.getClass();
                h1Var.k(null, bool);
                break;
        }
        return vf.r.f34459a;
    }
}
