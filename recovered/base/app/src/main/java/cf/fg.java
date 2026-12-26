package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3716h;

    public fg(String str, long j, String str2, String str3, String str4, String str5, int i4, List extras) {
        kotlin.jvm.internal.m.f(extras, "extras");
        this.f3709a = str;
        this.f3710b = j;
        this.f3711c = str2;
        this.f3712d = str3;
        this.f3713e = str4;
        this.f3714f = str5;
        this.f3715g = i4;
        this.f3716h = extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg)) {
            return false;
        }
        fg fgVar = (fg) obj;
        return this.f3709a.equals(fgVar.f3709a) && this.f3710b == fgVar.f3710b && this.f3711c.equals(fgVar.f3711c) && this.f3712d.equals(fgVar.f3712d) && this.f3713e.equals(fgVar.f3713e) && this.f3714f.equals(fgVar.f3714f) && this.f3715g == fgVar.f3715g && kotlin.jvm.internal.m.a(this.f3716h, fgVar.f3716h);
    }

    public final int hashCode() {
        return this.f3716h.hashCode() + com.google.android.recaptcha.internal.a.u(this.f3715g, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(this.f3709a.hashCode() * 31, this.f3710b, 31), 31, this.f3711c), 31, this.f3712d), 31, this.f3713e), 31, this.f3714f), 31);
    }

    public final String toString() {
        return "Rule(id=" + this.f3709a + ", bytes=" + this.f3710b + ", jarHash=" + this.f3711c + ", path=" + this.f3712d + ", originalClassHash=" + this.f3713e + ", patchHash=" + this.f3714f + ", patchBytes=" + this.f3715g + ", extras=" + this.f3716h + ')';
    }
}
