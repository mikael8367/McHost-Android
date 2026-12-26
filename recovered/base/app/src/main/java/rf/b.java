package rf;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31587d;

    public b(String method, String str, String str2, String str3) {
        m.f(method, "method");
        this.f31584a = method;
        this.f31585b = str;
        this.f31586c = str2;
        this.f31587d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return m.a(this.f31584a, bVar.f31584a) && m.a(this.f31585b, bVar.f31585b) && m.a(this.f31586c, bVar.f31586c) && m.a(this.f31587d, bVar.f31587d);
    }

    public final int hashCode() {
        return this.f31587d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f31584a.hashCode() * 31, 31, this.f31585b), 31, this.f31586c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request(method=");
        sb2.append(this.f31584a);
        sb2.append(", path=");
        sb2.append(this.f31585b);
        sb2.append(", body=");
        sb2.append(this.f31586c);
        sb2.append(", host=");
        return l.c.m(sb2, this.f31587d, ')');
    }
}
