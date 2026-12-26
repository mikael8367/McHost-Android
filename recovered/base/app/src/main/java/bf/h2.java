package bf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2476d;

    public h2(String str, String str2, Set set, String token) {
        kotlin.jvm.internal.m.f(token, "token");
        this.f2473a = str;
        this.f2474b = str2;
        this.f2475c = set;
        this.f2476d = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return kotlin.jvm.internal.m.a(this.f2473a, h2Var.f2473a) && kotlin.jvm.internal.m.a(this.f2474b, h2Var.f2474b) && kotlin.jvm.internal.m.a(this.f2475c, h2Var.f2475c) && kotlin.jvm.internal.m.a(this.f2476d, h2Var.f2476d);
    }

    public final int hashCode() {
        return this.f2476d.hashCode() + ((this.f2475c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f2473a.hashCode() * 31, 31, this.f2474b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemotePreview(serverId=");
        sb2.append(this.f2473a);
        sb2.append(", name=");
        sb2.append(this.f2474b);
        sb2.append(", permissions=");
        sb2.append(this.f2475c);
        sb2.append(", token=");
        return l.c.m(sb2, this.f2476d, ')');
    }
}
