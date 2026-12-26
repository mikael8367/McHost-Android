package c1;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2935d;

    public final void a(float f10, float f11, float f12, float f13) {
        this.f2932a = Math.max(f10, this.f2932a);
        this.f2933b = Math.max(f11, this.f2933b);
        this.f2934c = Math.min(f12, this.f2934c);
        this.f2935d = Math.min(f13, this.f2935d);
    }

    public final boolean b() {
        return this.f2932a >= this.f2934c || this.f2933b >= this.f2935d;
    }

    public final String toString() {
        return "MutableRect(" + sj.v(this.f2932a) + ", " + sj.v(this.f2933b) + ", " + sj.v(this.f2934c) + ", " + sj.v(this.f2935d) + ')';
    }
}
