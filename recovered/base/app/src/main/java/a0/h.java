package a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public f L;

    public h(f fVar) {
        this.L = fVar;
    }

    @Override // x0.n
    public final void s0() {
        f fVar = this.L;
        if (fVar != null) {
            fVar.f13a.l(this);
        }
        if (fVar != null) {
            fVar.f13a.b(this);
        }
        this.L = fVar;
    }

    @Override // x0.n
    public final void t0() {
        f fVar = this.L;
        if (fVar != null) {
            kotlin.jvm.internal.m.d(fVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            fVar.f13a.l(this);
        }
    }
}
