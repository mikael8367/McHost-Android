package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f31094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f31095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f31096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f31097i;

    public w3(boolean z2, String str, String str2, boolean z8, String str3, Long l10, Long l11, Boolean bool, String str4) {
        this.f31089a = z2;
        this.f31090b = str;
        this.f31091c = str2;
        this.f31092d = z8;
        this.f31093e = str3;
        this.f31094f = l10;
        this.f31095g = l11;
        this.f31096h = bool;
        this.f31097i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.f31089a == w3Var.f31089a && kotlin.jvm.internal.m.a(this.f31090b, w3Var.f31090b) && kotlin.jvm.internal.m.a(this.f31091c, w3Var.f31091c) && this.f31092d == w3Var.f31092d && kotlin.jvm.internal.m.a(this.f31093e, w3Var.f31093e) && kotlin.jvm.internal.m.a(this.f31094f, w3Var.f31094f) && kotlin.jvm.internal.m.a(this.f31095g, w3Var.f31095g) && kotlin.jvm.internal.m.a(this.f31096h, w3Var.f31096h) && kotlin.jvm.internal.m.a(this.f31097i, w3Var.f31097i);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(Boolean.hashCode(this.f31089a) * 31, 31, this.f31090b), 31, this.f31091c), 31, this.f31092d), 31, this.f31093e);
        Long l10 = this.f31094f;
        int iHashCode = (iD + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f31095g;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool = this.f31096h;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f31097i;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumVerificationResult(isPremium=");
        sb2.append(this.f31089a);
        sb2.append(", subscriptionState=");
        sb2.append(this.f31090b);
        sb2.append(", expiryTime=");
        sb2.append(this.f31091c);
        sb2.append(", lifetimePremium=");
        sb2.append(this.f31092d);
        sb2.append(", premiumSource=");
        sb2.append(this.f31093e);
        sb2.append(", paidPassUntil=");
        sb2.append(this.f31094f);
        sb2.append(", premiumChainUntil=");
        sb2.append(this.f31095g);
        sb2.append(", serverAcknowledged=");
        sb2.append(this.f31096h);
        sb2.append(", planPeriod=");
        return l.c.m(sb2, this.f31097i, ')');
    }
}
