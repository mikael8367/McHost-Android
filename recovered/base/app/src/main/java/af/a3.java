package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f423i;
    public final String j;

    public a3(String str, String str2, String str3, String str4, String str5, double d10, double d11, double d12, long j, String str6) {
        this.f415a = str;
        this.f416b = str2;
        this.f417c = str3;
        this.f418d = str4;
        this.f419e = str5;
        this.f420f = d10;
        this.f421g = d11;
        this.f422h = d12;
        this.f423i = j;
        this.j = str6;
    }

    public final String a() {
        return this.f419e;
    }

    public final String b() {
        return this.f418d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return kotlin.jvm.internal.m.a(this.f415a, a3Var.f415a) && kotlin.jvm.internal.m.a(this.f416b, a3Var.f416b) && kotlin.jvm.internal.m.a(this.f417c, a3Var.f417c) && kotlin.jvm.internal.m.a(this.f418d, a3Var.f418d) && kotlin.jvm.internal.m.a(this.f419e, a3Var.f419e) && Double.compare(this.f420f, a3Var.f420f) == 0 && Double.compare(this.f421g, a3Var.f421g) == 0 && Double.compare(this.f422h, a3Var.f422h) == 0 && this.f423i == a3Var.f423i && kotlin.jvm.internal.m.a(this.j, a3Var.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + s.f0.g((Double.hashCode(this.f422h) + ((Double.hashCode(this.f421g) + ((Double.hashCode(this.f420f) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f415a.hashCode() * 31, 31, this.f416b), 31, this.f417c), 31, this.f418d), 31, this.f419e)) * 31)) * 31)) * 31, this.f423i, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MapGrave(id=");
        sb2.append(this.f415a);
        sb2.append(", playerId=");
        sb2.append(this.f416b);
        sb2.append(", name=");
        sb2.append(this.f417c);
        sb2.append(", world=");
        sb2.append(this.f418d);
        sb2.append(", environment=");
        sb2.append(this.f419e);
        sb2.append(", x=");
        sb2.append(this.f420f);
        sb2.append(", y=");
        sb2.append(this.f421g);
        sb2.append(", z=");
        sb2.append(this.f422h);
        sb2.append(", createdAt=");
        sb2.append(this.f423i);
        sb2.append(", message=");
        return l.c.m(sb2, this.j, ')');
    }
}
