package bf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f2463i;

    public g3(String str, String str2, String str3, String str4, boolean z2, boolean z8, String str5, String str6, Set set) {
        this.f2455a = str;
        this.f2456b = str2;
        this.f2457c = str3;
        this.f2458d = str4;
        this.f2459e = z2;
        this.f2460f = z8;
        this.f2461g = str5;
        this.f2462h = str6;
        this.f2463i = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return kotlin.jvm.internal.m.a(this.f2455a, g3Var.f2455a) && kotlin.jvm.internal.m.a(this.f2456b, g3Var.f2456b) && kotlin.jvm.internal.m.a(this.f2457c, g3Var.f2457c) && kotlin.jvm.internal.m.a(this.f2458d, g3Var.f2458d) && this.f2459e == g3Var.f2459e && this.f2460f == g3Var.f2460f && kotlin.jvm.internal.m.a(this.f2461g, g3Var.f2461g) && kotlin.jvm.internal.m.a(this.f2462h, g3Var.f2462h) && kotlin.jvm.internal.m.a(this.f2463i, g3Var.f2463i);
    }

    public final int hashCode() {
        return this.f2463i.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.f(s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f2455a.hashCode() * 31, 31, this.f2456b), 31, this.f2457c), 31, this.f2458d), 31, this.f2459e), 31, this.f2460f), 31, this.f2461g), 31, this.f2462h);
    }

    public final String toString() {
        return "RemoteServerInfo(id=" + this.f2455a + ", localId=" + this.f2456b + ", name=" + this.f2457c + ", software=" + this.f2458d + ", owned=" + this.f2459e + ", enabled=" + this.f2460f + ", state=" + this.f2461g + ", availability=" + this.f2462h + ", permissions=" + this.f2463i + ')';
    }
}
