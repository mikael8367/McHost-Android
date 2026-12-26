package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25768f;

    public o0(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f25763a = str;
        this.f25764b = str2;
        this.f25765c = str3;
        this.f25766d = str4;
        this.f25767e = str5;
        this.f25768f = str6;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            o0 o0Var = (o0) ((b2) obj);
            String str5 = o0Var.f25768f;
            String str6 = o0Var.f25767e;
            String str7 = o0Var.f25766d;
            String str8 = o0Var.f25765c;
            if (this.f25763a.equals(o0Var.f25763a) && this.f25764b.equals(o0Var.f25764b) && ((str = this.f25765c) != null ? str.equals(str8) : str8 == null) && ((str2 = this.f25766d) != null ? str2.equals(str7) : str7 == null) && ((str3 = this.f25767e) != null ? str3.equals(str6) : str6 == null) && ((str4 = this.f25768f) != null ? str4.equals(str5) : str5 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f25763a.hashCode() ^ 1000003) * 1000003) ^ this.f25764b.hashCode()) * 1000003;
        String str = this.f25765c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f25766d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f25767e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f25768f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f25763a);
        sb2.append(", version=");
        sb2.append(this.f25764b);
        sb2.append(", displayVersion=");
        sb2.append(this.f25765c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f25766d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f25767e);
        sb2.append(", developmentPlatformVersion=");
        return l.c.n(sb2, this.f25768f, "}");
    }
}
