package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements f1, g, yg.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f36175a;

    public s0(q0 q0Var) {
        this.f36175a = q0Var;
    }

    @Override // yg.p
    public final g a(ag.h hVar, int i4, wg.a aVar) {
        return (((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != wg.a.f35066b) ? k.r(this, hVar, i4, aVar) : this;
    }

    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) {
        return this.f36175a.collect(hVar, cVar);
    }

    @Override // xg.f1
    public final Object getValue() {
        return this.f36175a.getValue();
    }
}
