package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f30672e;

    public g6(long j, long j10, long j11, long j12, long j13) {
        this.f30668a = j;
        this.f30669b = j10;
        this.f30670c = j11;
        this.f30671d = j12;
        this.f30672e = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) obj;
        return this.f30668a == g6Var.f30668a && this.f30669b == g6Var.f30669b && this.f30670c == g6Var.f30670c && this.f30671d == g6Var.f30671d && this.f30672e == g6Var.f30672e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30672e) + s.f0.g(s.f0.g(s.f0.g(Long.hashCode(this.f30668a) * 31, this.f30669b, 31), this.f30670c, 31), this.f30671d, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Game(deaths=");
        sb2.append(this.f30668a);
        sb2.append(", mobKills=");
        sb2.append(this.f30669b);
        sb2.append(", blocksMined=");
        sb2.append(this.f30670c);
        sb2.append(", distanceCm=");
        sb2.append(this.f30671d);
        sb2.append(", playTicks=");
        return s.f0.p(sb2, this.f30672e, ')');
    }
}
