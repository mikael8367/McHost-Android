package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f25601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f25603i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t2 f25604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x1 f25605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u1 f25606m;

    public d0(String str, String str2, int i4, String str3, String str4, String str5, String str6, String str7, String str8, t2 t2Var, x1 x1Var, u1 u1Var) {
        this.f25596b = str;
        this.f25597c = str2;
        this.f25598d = i4;
        this.f25599e = str3;
        this.f25600f = str4;
        this.f25601g = str5;
        this.f25602h = str6;
        this.f25603i = str7;
        this.j = str8;
        this.f25604k = t2Var;
        this.f25605l = x1Var;
        this.f25606m = u1Var;
    }

    public final c0 a() {
        c0 c0Var = new c0();
        c0Var.f25567a = this.f25596b;
        c0Var.f25568b = this.f25597c;
        c0Var.f25569c = this.f25598d;
        c0Var.f25570d = this.f25599e;
        c0Var.f25571e = this.f25600f;
        c0Var.f25572f = this.f25601g;
        c0Var.f25573g = this.f25602h;
        c0Var.f25574h = this.f25603i;
        c0Var.f25575i = this.j;
        c0Var.j = this.f25604k;
        c0Var.f25576k = this.f25605l;
        c0Var.f25577l = this.f25606m;
        c0Var.f25578m = (byte) 1;
        return c0Var;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        t2 t2Var;
        x1 x1Var;
        u1 u1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u2) {
            d0 d0Var = (d0) ((u2) obj);
            u1 u1Var2 = d0Var.f25606m;
            x1 x1Var2 = d0Var.f25605l;
            t2 t2Var2 = d0Var.f25604k;
            String str4 = d0Var.f25602h;
            String str5 = d0Var.f25601g;
            String str6 = d0Var.f25600f;
            if (this.f25596b.equals(d0Var.f25596b) && this.f25597c.equals(d0Var.f25597c) && this.f25598d == d0Var.f25598d && this.f25599e.equals(d0Var.f25599e) && ((str = this.f25600f) != null ? str.equals(str6) : str6 == null) && ((str2 = this.f25601g) != null ? str2.equals(str5) : str5 == null) && ((str3 = this.f25602h) != null ? str3.equals(str4) : str4 == null) && this.f25603i.equals(d0Var.f25603i) && this.j.equals(d0Var.j) && ((t2Var = this.f25604k) != null ? t2Var.equals(t2Var2) : t2Var2 == null) && ((x1Var = this.f25605l) != null ? x1Var.equals(x1Var2) : x1Var2 == null) && ((u1Var = this.f25606m) != null ? u1Var.equals(u1Var2) : u1Var2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f25596b.hashCode() ^ 1000003) * 1000003) ^ this.f25597c.hashCode()) * 1000003) ^ this.f25598d) * 1000003) ^ this.f25599e.hashCode()) * 1000003;
        String str = this.f25600f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f25601g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f25602h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f25603i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        t2 t2Var = this.f25604k;
        int iHashCode5 = (iHashCode4 ^ (t2Var == null ? 0 : t2Var.hashCode())) * 1000003;
        x1 x1Var = this.f25605l;
        int iHashCode6 = (iHashCode5 ^ (x1Var == null ? 0 : x1Var.hashCode())) * 1000003;
        u1 u1Var = this.f25606m;
        return iHashCode6 ^ (u1Var != null ? u1Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f25596b + ", gmpAppId=" + this.f25597c + ", platform=" + this.f25598d + ", installationUuid=" + this.f25599e + ", firebaseInstallationId=" + this.f25600f + ", firebaseAuthenticationToken=" + this.f25601g + ", appQualitySessionId=" + this.f25602h + ", buildVersion=" + this.f25603i + ", displayVersion=" + this.j + ", session=" + this.f25604k + ", ndkPayload=" + this.f25605l + ", appExitInfo=" + this.f25606m + "}";
    }
}
