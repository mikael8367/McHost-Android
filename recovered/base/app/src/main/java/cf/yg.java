package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5373c;

    public yg(String str, int i4, String str2) {
        this.f5371a = str;
        this.f5372b = str2;
        this.f5373c = i4;
    }

    public final String a() {
        return this.f5372b;
    }

    public final int b() {
        return this.f5373c;
    }

    public final String c() {
        return this.f5371a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg)) {
            return false;
        }
        yg ygVar = (yg) obj;
        return this.f5371a.equals(ygVar.f5371a) && this.f5372b.equals(ygVar.f5372b) && this.f5373c == ygVar.f5373c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5373c, com.google.android.recaptcha.internal.a.d(this.f5371a.hashCode() * 31, 31, this.f5372b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=");
        sb2.append(this.f5371a);
        sb2.append(", bridgeSha256=");
        sb2.append(this.f5372b);
        sb2.append(", originalJarCount=");
        return l.c.f(this.f5373c, ", originalJarsUnchanged=true)", sb2);
    }
}
