package bf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2365c;

    public c1(String str, String str2, Set set) {
        this.f2363a = str;
        this.f2364b = str2;
        this.f2365c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return kotlin.jvm.internal.m.a(this.f2363a, c1Var.f2363a) && kotlin.jvm.internal.m.a(this.f2364b, c1Var.f2364b) && kotlin.jvm.internal.m.a(this.f2365c, c1Var.f2365c);
    }

    public final int hashCode() {
        return this.f2365c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f2363a.hashCode() * 31, 31, this.f2364b);
    }

    public final String toString() {
        return "RemoteGrantInfo(uid=" + this.f2363a + ", name=" + this.f2364b + ", permissions=" + this.f2365c + ')';
    }
}
