package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36054a;

    @Override // xg.a1
    public final g a(yg.x xVar) {
        switch (this.f36054a) {
            case 0:
                y0 y0Var = y0.f36214a;
                return new i();
            default:
                return new d6.f(new qf.q0(xVar, (ag.c) null, 22));
        }
    }

    public final String toString() {
        switch (this.f36054a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
