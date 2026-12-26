package cc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3127c;

    public a(String str, long j, long j10) {
        this.f3125a = str;
        this.f3126b = j;
        this.f3127c = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3125a.equals(aVar.f3125a) && this.f3126b == aVar.f3126b && this.f3127c == aVar.f3127c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3125a.hashCode() ^ 1000003) * 1000003;
        long j = this.f3126b;
        long j10 = this.f3127c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f3125a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f3126b);
        sb2.append(", tokenCreationTimestamp=");
        return a4.a.g(this.f3127c, "}", sb2);
    }
}
