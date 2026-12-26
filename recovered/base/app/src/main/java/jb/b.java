package jb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24920f;

    public b(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f24916b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f24917c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f24918d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f24919e = str4;
        this.f24920f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            b bVar = (b) ((n) obj);
            if (this.f24916b.equals(bVar.f24916b) && this.f24917c.equals(bVar.f24917c) && this.f24918d.equals(bVar.f24918d) && this.f24919e.equals(bVar.f24919e) && this.f24920f == bVar.f24920f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f24916b.hashCode() ^ 1000003) * 1000003) ^ this.f24917c.hashCode()) * 1000003) ^ this.f24918d.hashCode()) * 1000003) ^ this.f24919e.hashCode()) * 1000003;
        long j = this.f24920f;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f24916b);
        sb2.append(", parameterKey=");
        sb2.append(this.f24917c);
        sb2.append(", parameterValue=");
        sb2.append(this.f24918d);
        sb2.append(", variantId=");
        sb2.append(this.f24919e);
        sb2.append(", templateVersion=");
        return a4.a.g(this.f24920f, "}", sb2);
    }
}
