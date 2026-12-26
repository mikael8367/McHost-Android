package e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20636b;

    public e(long j, long j10) {
        if (j10 == 0) {
            this.f20635a = 0L;
            this.f20636b = 1L;
        } else {
            this.f20635a = j;
            this.f20636b = j10;
        }
    }

    public final String toString() {
        return this.f20635a + "/" + this.f20636b;
    }
}
