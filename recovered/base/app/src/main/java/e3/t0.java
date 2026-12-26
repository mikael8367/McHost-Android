package e3;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class t0 extends s0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x2.c f20602m;

    public t0(z0 z0Var, WindowInsets windowInsets) {
        super(z0Var, windowInsets);
        this.f20602m = null;
    }

    @Override // e3.x0
    public z0 b() {
        return z0.c(null, this.f20596c.consumeStableInsets());
    }

    @Override // e3.x0
    public z0 c() {
        return z0.c(null, this.f20596c.consumeSystemWindowInsets());
    }

    @Override // e3.x0
    public final x2.c i() {
        if (this.f20602m == null) {
            WindowInsets windowInsets = this.f20596c;
            this.f20602m = x2.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f20602m;
    }

    @Override // e3.x0
    public boolean n() {
        return this.f20596c.isConsumed();
    }

    @Override // e3.x0
    public void s(x2.c cVar) {
        this.f20602m = cVar;
    }
}
