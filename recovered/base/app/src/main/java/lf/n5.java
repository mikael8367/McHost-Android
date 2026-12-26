package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n5 implements kg.a {
    public final /* synthetic */ l0.t0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.i f27240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.l2 f27241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe.g f27243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27244f;

    public n5(boolean z2, xe.i iVar, gf.l2 l2Var, boolean z8, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f27239a = z2;
        this.f27240b = iVar;
        this.f27241c = l2Var;
        this.f27242d = z8;
        this.f27243e = gVar;
        this.f27244f = t0Var;
        this.C = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // kg.a
    public final Object invoke() {
        xe.g gVar;
        boolean z2 = this.f27239a;
        gf.l2 l2Var = this.f27241c;
        if (z2) {
            xe.i iVar = xe.i.f35982c;
            xe.i iVar2 = this.f27240b;
            if (iVar2 == iVar || iVar2 == xe.i.f35981b) {
                l2Var.l0();
            } else if (this.f27242d) {
                x.y0(this.f27244f, true);
            } else {
                gVar = this.f27243e;
                if (l2Var.v(gVar)) {
                    l2Var.k0(gVar);
                } else {
                    this.C.setValue(gVar);
                }
            }
        } else if (this.f27242d) {
            x.y0(this.f27244f, true);
        } else {
            gVar = this.f27243e;
            if (l2Var.v(gVar)) {
                l2Var.k0(gVar);
            } else {
                this.C.setValue(gVar);
            }
        }
        return vf.r.f34459a;
    }
}
