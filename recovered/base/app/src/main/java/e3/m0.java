package e3;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f20576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Interpolator f20577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20578c;

    public m0(Interpolator interpolator, long j) {
        this.f20577b = interpolator;
        this.f20578c = j;
    }

    public long a() {
        return this.f20578c;
    }

    public float b() {
        Interpolator interpolator = this.f20577b;
        return interpolator != null ? interpolator.getInterpolation(this.f20576a) : this.f20576a;
    }

    public void c(float f10) {
        this.f20576a = f10;
    }
}
