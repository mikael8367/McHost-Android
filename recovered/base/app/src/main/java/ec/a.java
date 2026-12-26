package ec;

import t.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f20849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20850e;

    public a(String str, String str2, String str3, b bVar, int i4) {
        this.f20846a = str;
        this.f20847b = str2;
        this.f20848c = str3;
        this.f20849d = bVar;
        this.f20850e = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i4 = aVar.f20850e;
        b bVar = aVar.f20849d;
        String str = aVar.f20848c;
        String str2 = aVar.f20847b;
        String str3 = aVar.f20846a;
        String str4 = this.f20846a;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = this.f20847b;
        if (str5 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str5.equals(str2)) {
            return false;
        }
        String str6 = this.f20848c;
        if (str6 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str6.equals(str)) {
            return false;
        }
        b bVar2 = this.f20849d;
        if (bVar2 == null) {
            if (bVar != null) {
                return false;
            }
        } else if (!bVar2.equals(bVar)) {
            return false;
        }
        int i10 = this.f20850e;
        if (i10 == 0) {
            return i4 == 0;
        }
        return f.b(i10, i4);
    }

    public final int hashCode() {
        String str = this.f20846a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f20847b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f20848c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f20849d;
        int iHashCode4 = (iHashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        int i4 = this.f20850e;
        return (i4 != 0 ? f.d(i4) : 0) ^ iHashCode4;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("InstallationResponse{uri=");
        sb2.append(this.f20846a);
        sb2.append(", fid=");
        sb2.append(this.f20847b);
        sb2.append(", refreshToken=");
        sb2.append(this.f20848c);
        sb2.append(", authToken=");
        sb2.append(this.f20849d);
        sb2.append(", responseCode=");
        int i4 = this.f20850e;
        if (i4 != 1) {
            str = i4 != 2 ? "null" : "BAD_CONFIG";
        } else {
            str = "OK";
        }
        sb2.append(str);
        sb2.append("}");
        return sb2.toString();
    }
}
