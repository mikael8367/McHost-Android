package e7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20748b;

    public a(int i4, long j) {
        if (i4 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f20747a = i4;
        this.f20748b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.f.b(this.f20747a, aVar.f20747a) && this.f20748b == aVar.f20748b;
    }

    public final int hashCode() {
        int iD = (t.f.d(this.f20747a) ^ 1000003) * 1000003;
        long j = this.f20748b;
        return iD ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        int i4 = this.f20747a;
        if (i4 == 1) {
            str = "OK";
        } else if (i4 == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i4 != 3) {
            str = i4 != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb2.append(str);
        sb2.append(", nextRequestWaitMillis=");
        return a4.a.g(this.f20748b, "}", sb2);
    }
}
