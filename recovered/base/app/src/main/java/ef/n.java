package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21041b;

    public n(String headline, String str) {
        kotlin.jvm.internal.m.f(headline, "headline");
        this.f21040a = headline;
        this.f21041b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.m.a(this.f21040a, nVar.f21040a) && kotlin.jvm.internal.m.a(this.f21041b, nVar.f21041b);
    }

    public final int hashCode() {
        return this.f21041b.hashCode() + (this.f21040a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumOfferTerms(headline=");
        sb2.append(this.f21040a);
        sb2.append(", details=");
        return l.c.m(sb2, this.f21041b, ')');
    }
}
