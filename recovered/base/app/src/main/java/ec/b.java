package ec;

import t.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20853c;

    public b(String str, long j, int i4) {
        this.f20851a = str;
        this.f20852b = j;
        this.f20853c = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i4 = bVar.f20853c;
        String str = bVar.f20851a;
        String str2 = this.f20851a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f20852b != bVar.f20852b) {
            return false;
        }
        int i10 = this.f20853c;
        if (i10 == 0) {
            return i4 == 0;
        }
        return f.b(i10, i4);
    }

    public final int hashCode() {
        String str = this.f20851a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f20852b;
        int i4 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        int i10 = this.f20853c;
        return (i10 != 0 ? f.d(i10) : 0) ^ i4;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TokenResult{token=");
        sb2.append(this.f20851a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f20852b);
        sb2.append(", responseCode=");
        int i4 = this.f20853c;
        if (i4 == 1) {
            str = "OK";
        } else if (i4 != 2) {
            str = i4 != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb2.append(str);
        sb2.append("}");
        return sb2.toString();
    }
}
