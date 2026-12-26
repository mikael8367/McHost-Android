package hb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23254c;

    public b(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f23252a = str;
        this.f23253b = str2;
        this.f23254c = str3;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            String str3 = bVar.f23254c;
            String str4 = bVar.f23253b;
            if (this.f23252a.equals(bVar.f23252a) && ((str = this.f23253b) != null ? str.equals(str4) : str4 == null) && ((str2 = this.f23254c) != null ? str2.equals(str3) : str3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f23252a.hashCode() ^ 1000003) * 1000003;
        String str = this.f23253b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f23254c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f23252a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f23253b);
        sb2.append(", firebaseAuthenticationToken=");
        return l.c.n(sb2, this.f23254c, "}");
    }
}
