package e3;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class p0 extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f20587c;

    public p0() {
        this.f20587c = d1.n.f();
    }

    @Override // e3.r0
    public z0 b() {
        a();
        z0 z0VarC = z0.c(null, this.f20587c.build());
        z0VarC.f20619a.q(this.f20591b);
        return z0VarC;
    }

    @Override // e3.r0
    public void d(x2.c cVar) {
        this.f20587c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // e3.r0
    public void e(x2.c cVar) {
        this.f20587c.setStableInsets(cVar.d());
    }

    @Override // e3.r0
    public void f(x2.c cVar) {
        this.f20587c.setSystemGestureInsets(cVar.d());
    }

    @Override // e3.r0
    public void g(x2.c cVar) {
        this.f20587c.setSystemWindowInsets(cVar.d());
    }

    @Override // e3.r0
    public void h(x2.c cVar) {
        this.f20587c.setTappableElementInsets(cVar.d());
    }

    public p0(z0 z0Var) {
        WindowInsets.Builder builderF;
        super(z0Var);
        WindowInsets windowInsetsB = z0Var.b();
        if (windowInsetsB != null) {
            builderF = d1.n.g(windowInsetsB);
        } else {
            builderF = d1.n.f();
        }
        this.f20587c = builderF;
    }
}
