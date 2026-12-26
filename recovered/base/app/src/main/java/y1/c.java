package y1;

import s1.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends x0.n implements h1 {
    public boolean J;
    public final boolean K;
    public kg.c L;

    public c(boolean z2, boolean z8, kg.c cVar) {
        this.J = z2;
        this.K = z8;
        this.L = cVar;
    }

    @Override // s1.h1
    public final boolean G() {
        return this.K;
    }

    @Override // s1.h1
    public final void g0(j jVar) {
        this.L.invoke(jVar);
    }

    @Override // s1.h1
    public final boolean l0() {
        return this.J;
    }
}
