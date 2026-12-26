package t1;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f32706a;

    public s0(ViewConfiguration viewConfiguration) {
        this.f32706a = viewConfiguration;
    }

    @Override // t1.e2
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // t1.e2
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // t1.e2
    public final float d() {
        return this.f32706a.getScaledMaximumFlingVelocity();
    }

    @Override // t1.e2
    public final float e() {
        return this.f32706a.getScaledTouchSlop();
    }
}
