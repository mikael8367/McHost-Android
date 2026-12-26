package e3;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class v0 extends u0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x2.c f20609n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x2.c f20610o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x2.c f20611p;

    public v0(z0 z0Var, WindowInsets windowInsets) {
        super(z0Var, windowInsets);
        this.f20609n = null;
        this.f20610o = null;
        this.f20611p = null;
    }

    @Override // e3.x0
    public x2.c h() {
        if (this.f20610o == null) {
            this.f20610o = x2.c.c(this.f20596c.getMandatorySystemGestureInsets());
        }
        return this.f20610o;
    }

    @Override // e3.x0
    public x2.c j() {
        if (this.f20609n == null) {
            this.f20609n = x2.c.c(this.f20596c.getSystemGestureInsets());
        }
        return this.f20609n;
    }

    @Override // e3.x0
    public x2.c l() {
        if (this.f20611p == null) {
            this.f20611p = x2.c.c(this.f20596c.getTappableElementInsets());
        }
        return this.f20611p;
    }

    @Override // e3.s0, e3.x0
    public z0 m(int i4, int i10, int i11, int i12) {
        return z0.c(null, this.f20596c.inset(i4, i10, i11, i12));
    }

    @Override // e3.t0, e3.x0
    public void s(x2.c cVar) {
    }
}
