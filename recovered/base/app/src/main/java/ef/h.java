package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r1 f20970f = new r1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20975e;

    public h(int i4, long j, String str, String str2, String str3) {
        this.f20971a = str;
        this.f20972b = str2;
        this.f20973c = i4;
        this.f20974d = j;
        this.f20975e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.m.a(this.f20971a, hVar.f20971a) && kotlin.jvm.internal.m.a(this.f20972b, hVar.f20972b) && this.f20973c == hVar.f20973c && this.f20974d == hVar.f20974d && kotlin.jvm.internal.m.a(this.f20975e, hVar.f20975e);
    }

    public final int hashCode() {
        return this.f20975e.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.u(this.f20973c, com.google.android.recaptcha.internal.a.d(this.f20971a.hashCode() * 31, 31, this.f20972b), 31), this.f20974d, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GiftCode(code=");
        sb2.append(this.f20971a);
        sb2.append(", productId=");
        sb2.append(this.f20972b);
        sb2.append(", days=");
        sb2.append(this.f20973c);
        sb2.append(", expiresAt=");
        sb2.append(this.f20974d);
        sb2.append(", state=");
        return l.c.m(sb2, this.f20975e, ')');
    }
}
