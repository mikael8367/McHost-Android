package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements l0.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2466b;

    public /* synthetic */ h0(l0 l0Var, int i4) {
        this.f2465a = i4;
        this.f2466b = l0Var;
    }

    @Override // l0.c0
    public final void a() {
        switch (this.f2465a) {
            case 0:
                this.f2466b.c(false);
                break;
            default:
                l0 l0Var = this.f2466b;
                l0Var.f2538f.j(null);
                l0Var.f2539g.j(null);
                break;
        }
    }
}
