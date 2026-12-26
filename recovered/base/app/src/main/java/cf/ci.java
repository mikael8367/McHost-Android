package cf;

import com.unity3d.ads.BuildConfig;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q7 f3434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3437i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f3441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f3442o;

    public ci(String str, String str2, String str3, long j, String str4, q7 loader, String str5, int i4, String str6, String str7, String str8, String str9, long j10, String str10, String str11) {
        kotlin.jvm.internal.m.f(loader, "loader");
        this.f3429a = str;
        this.f3430b = str2;
        this.f3431c = str3;
        this.f3432d = j;
        this.f3433e = str4;
        this.f3434f = loader;
        this.f3435g = str5;
        this.f3436h = i4;
        this.f3437i = str6;
        this.j = str7;
        this.f3438k = str8;
        this.f3439l = str9;
        this.f3440m = j10;
        this.f3441n = str10;
        this.f3442o = str11;
    }

    public final boolean a(i6 caps) {
        kotlin.jvm.internal.m.f(caps, "caps");
        o6 o6Var = caps.f3969a;
        q7 q7Var = this.f3434f;
        String str = this.f3433e;
        String str2 = this.f3435g;
        if (caps.a(q7Var, str, str2) != null) {
            return false;
        }
        int i4 = this.f3436h;
        Integer numY = jg.y(str, q7Var, str2, Integer.valueOf(i4));
        if (numY != null && i4 == numY.intValue() && o6Var.f4490a.contains(Integer.valueOf(i4)) && o6Var.f4492c >= 768) {
            return o6Var.f4493d >= (this.f3432d * ((long) 2)) + 1073741824;
        }
        return false;
    }

    public final boolean b(dc value) {
        kotlin.jvm.internal.m.f(value, "value");
        z zVar = value.j;
        qj qjVar = value.f3520a;
        if (qjVar.f4717a != u8.f4992b || !kotlin.jvm.internal.m.a(qjVar.f4718b, this.f3429a) || !kotlin.jvm.internal.m.a(value.f3521b, this.f3430b) || !kotlin.jvm.internal.m.a(value.f3526g, BuildConfig.BUILD_TYPE) || !zVar.f5398d.equalsIgnoreCase(this.f3431c) || zVar.f5397c != this.f3432d || !value.f3524e.contains(this.f3433e)) {
            return false;
        }
        List list = value.f3525f;
        String lowerCase = this.f3434f.name().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        return kotlin.jvm.internal.m.a(list, th.E(lowerCase));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) obj;
        return kotlin.jvm.internal.m.a(this.f3429a, ciVar.f3429a) && kotlin.jvm.internal.m.a(this.f3430b, ciVar.f3430b) && kotlin.jvm.internal.m.a(this.f3431c, ciVar.f3431c) && this.f3432d == ciVar.f3432d && kotlin.jvm.internal.m.a(this.f3433e, ciVar.f3433e) && this.f3434f == ciVar.f3434f && kotlin.jvm.internal.m.a(this.f3435g, ciVar.f3435g) && this.f3436h == ciVar.f3436h && kotlin.jvm.internal.m.a(this.f3437i, ciVar.f3437i) && kotlin.jvm.internal.m.a(this.j, ciVar.j) && kotlin.jvm.internal.m.a(this.f3438k, ciVar.f3438k) && kotlin.jvm.internal.m.a(this.f3439l, ciVar.f3439l) && this.f3440m == ciVar.f3440m && kotlin.jvm.internal.m.a(this.f3441n, ciVar.f3441n) && kotlin.jvm.internal.m.a(this.f3442o, ciVar.f3442o);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f3436h, com.google.android.recaptcha.internal.a.d((this.f3434f.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3429a.hashCode() * 31, 31, this.f3430b), 31, this.f3431c), this.f3432d, 31), 31, this.f3433e)) * 31, 31, this.f3435g), 31), 31, this.f3437i), 31, this.j), 31, this.f3438k);
        String str = this.f3439l;
        return this.f3442o.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g((iD + (str == null ? 0 : str.hashCode())) * 31, this.f3440m, 31), 31, this.f3441n);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Record(project=");
        sb2.append(this.f3429a);
        sb2.append(", release=");
        sb2.append(this.f3430b);
        sb2.append(", hash=");
        sb2.append(this.f3431c);
        sb2.append(", bytes=");
        sb2.append(this.f3432d);
        sb2.append(", minecraft=");
        sb2.append(this.f3433e);
        sb2.append(", loader=");
        sb2.append(this.f3434f);
        sb2.append(", loaderVersion=");
        sb2.append(this.f3435g);
        sb2.append(", java=");
        sb2.append(this.f3436h);
        sb2.append(", title=");
        sb2.append(this.f3437i);
        sb2.append(", slug=");
        sb2.append(this.j);
        sb2.append(", summary=");
        sb2.append(this.f3438k);
        sb2.append(", icon=");
        sb2.append(this.f3439l);
        sb2.append(", downloads=");
        sb2.append(this.f3440m);
        sb2.append(", published=");
        sb2.append(this.f3441n);
        sb2.append(", updated=");
        return l.c.m(sb2, this.f3442o, ')');
    }
}
