package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31722b;

    public h0(float f10, m2.b bVar) {
        this.f31721a = f10;
        float fB = bVar.b();
        float f11 = i0.f31723a;
        this.f31722b = fB * 386.0878f * 160.0f * 0.84f;
    }

    public final g0 a(float f10) {
        double dB = b(f10);
        double d10 = i0.f31723a;
        double d11 = d10 - 1.0d;
        return new g0(f10, (float) (Math.exp((d10 / d11) * dB) * ((double) (this.f31721a * this.f31722b))), (long) (Math.exp(dB / d11) * 1000.0d));
    }

    public final double b(float f10) {
        float[] fArr = b.f31688a;
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (this.f31721a * this.f31722b)));
    }
}
