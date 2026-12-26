package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends x0.n implements s1.l, s1.x0 {
    public z.v J;
    public boolean K;

    @Override // s1.x0
    public final void b0() {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        s1.f.y(this, new a0.g(23, c0Var, this));
        z.v vVar = (z.v) c0Var.f26126a;
        if (this.K) {
            z.v vVar2 = this.J;
            if (vVar2 != null) {
                vVar2.b();
            }
            if (vVar != null) {
                vVar.a();
            } else {
                vVar = null;
            }
            this.J = vVar;
        }
    }

    @Override // x0.n
    public final void u0() {
        z.v vVar = this.J;
        if (vVar != null) {
            vVar.b();
        }
        this.J = null;
    }
}
