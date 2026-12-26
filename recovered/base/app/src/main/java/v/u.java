package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33834a;

    public final float a(long j) {
        switch (this.f33834a) {
            case 0:
                return c1.c.c(j);
            case 1:
                return Math.abs(c1.c.d(j));
            default:
                return Math.abs(c1.c.e(j));
        }
    }

    public final long b(float f10, long j) {
        switch (this.f33834a) {
            case 0:
                float fC = c1.c.c(j);
                return c1.c.f(j, c1.c.h(f10, d9.a.a(c1.c.d(j) / fC, c1.c.e(j) / fC)));
            case 1:
                return d9.a.a(c1.c.d(j) - (Math.signum(c1.c.d(j)) * f10), c1.c.e(j));
            default:
                return d9.a.a(c1.c.d(j), c1.c.e(j) - (Math.signum(c1.c.e(j)) * f10));
        }
    }
}
