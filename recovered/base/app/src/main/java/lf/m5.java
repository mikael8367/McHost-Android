package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.l2 f27206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f27207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27208d;

    public m5(boolean z2, gf.l2 l2Var, xe.g gVar, l0.t0 t0Var) {
        this.f27205a = z2;
        this.f27206b = l2Var;
        this.f27207c = gVar;
        this.f27208d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        if (this.f27205a) {
            x.y0(this.f27208d, true);
        } else {
            this.f27206b.b0(this.f27207c.f35954a, true);
        }
        return vf.r.f34459a;
    }
}
