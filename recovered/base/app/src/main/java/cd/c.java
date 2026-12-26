package cd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3167f;

    public c(String str, String str2, String str3, String str4, long j) {
        this.f3163b = str;
        this.f3164c = str2;
        this.f3165d = str3;
        this.f3166e = str4;
        this.f3167f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            c cVar = (c) ((e) obj);
            if (this.f3163b.equals(cVar.f3163b) && this.f3164c.equals(cVar.f3164c) && this.f3165d.equals(cVar.f3165d) && this.f3166e.equals(cVar.f3166e) && this.f3167f == cVar.f3167f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f3163b.hashCode() ^ 1000003) * 1000003) ^ this.f3164c.hashCode()) * 1000003) ^ this.f3165d.hashCode()) * 1000003) ^ this.f3166e.hashCode()) * 1000003;
        long j = this.f3167f;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f3163b);
        sb2.append(", variantId=");
        sb2.append(this.f3164c);
        sb2.append(", parameterKey=");
        sb2.append(this.f3165d);
        sb2.append(", parameterValue=");
        sb2.append(this.f3166e);
        sb2.append(", templateVersion=");
        return a4.a.g(this.f3167f, "}", sb2);
    }
}
