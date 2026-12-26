package e3;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f20572d;

    public l0(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f20572d = windowInsetsAnimation;
    }

    @Override // e3.m0
    public final long a() {
        return this.f20572d.getDurationMillis();
    }

    @Override // e3.m0
    public final float b() {
        return this.f20572d.getInterpolatedFraction();
    }

    @Override // e3.m0
    public final void c(float f10) {
        this.f20572d.setFraction(f10);
    }
}
