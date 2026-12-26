package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c3 f30871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f30873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f30874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f30875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f30876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f30878h;

    public o3(c3 c3Var, String str, Boolean bool, Boolean bool2, Integer num, Long l10, String str2, String str3) {
        this.f30871a = c3Var;
        this.f30872b = str;
        this.f30873c = bool;
        this.f30874d = bool2;
        this.f30875e = num;
        this.f30876f = l10;
        this.f30877g = str2;
        this.f30878h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return this.f30871a == o3Var.f30871a && kotlin.jvm.internal.m.a(this.f30872b, o3Var.f30872b) && kotlin.jvm.internal.m.a(this.f30873c, o3Var.f30873c) && kotlin.jvm.internal.m.a(this.f30874d, o3Var.f30874d) && kotlin.jvm.internal.m.a(this.f30875e, o3Var.f30875e) && kotlin.jvm.internal.m.a(this.f30876f, o3Var.f30876f) && kotlin.jvm.internal.m.a(this.f30877g, o3Var.f30877g) && kotlin.jvm.internal.m.a(this.f30878h, o3Var.f30878h);
    }

    public final int hashCode() {
        int iHashCode = this.f30871a.hashCode() * 31;
        String str = this.f30872b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f30873c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f30874d;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f30875e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.f30876f;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.f30877g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f30878h;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumSubscriptionStatus(payment=");
        sb2.append(this.f30871a);
        sb2.append(", productId=");
        sb2.append(this.f30872b);
        sb2.append(", autoRenewing=");
        sb2.append(this.f30873c);
        sb2.append(", inTrial=");
        sb2.append(this.f30874d);
        sb2.append(", trialDaysLeft=");
        sb2.append(this.f30875e);
        sb2.append(", trialEndsAtMs=");
        sb2.append(this.f30876f);
        sb2.append(", period=");
        sb2.append(this.f30877g);
        sb2.append(", priceAfterTrial=");
        return l.c.m(sb2, this.f30878h, ')');
    }
}
