package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x0.n implements r1.e, s1.p {
    public boolean J;
    public s1.w0 K;

    @Override // s1.p
    public final void D(s1.w0 w0Var) {
        this.K = w0Var;
        if (this.J) {
            if (!w0Var.E0().I) {
                kg.c cVar = this.I ? (kg.c) d(g0.f33087a) : null;
                if (cVar != null) {
                    cVar.invoke(null);
                    return;
                }
                return;
            }
            s1.w0 w0Var2 = this.K;
            if (w0Var2 == null || !w0Var2.E0().I) {
                return;
            }
            kg.c cVar2 = this.I ? (kg.c) d(g0.f33087a) : null;
            if (cVar2 != null) {
                cVar2.invoke(this.K);
            }
        }
    }
}
