package e3;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends v0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z0 f20612q = z0.c(null, WindowInsets.CONSUMED);

    public w0(z0 z0Var, WindowInsets windowInsets) {
        super(z0Var, windowInsets);
    }

    @Override // e3.s0, e3.x0
    public x2.c f(int i4) {
        return x2.c.c(this.f20596c.getInsets(y0.a(i4)));
    }

    @Override // e3.s0, e3.x0
    public x2.c g(int i4) {
        return x2.c.c(this.f20596c.getInsetsIgnoringVisibility(y0.a(i4)));
    }

    @Override // e3.s0, e3.x0
    public boolean p(int i4) {
        return this.f20596c.isVisible(y0.a(i4));
    }

    @Override // e3.s0, e3.x0
    public final void d(View view) {
    }
}
