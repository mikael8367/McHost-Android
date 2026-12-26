package cf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ne {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4442i;
    public final ArrayList j;

    public ne(String str, String str2, String str3, String str4, ArrayList arrayList, String str5, String url, long j, String str6, ArrayList arrayList2) {
        kotlin.jvm.internal.m.f(url, "url");
        this.f4434a = str;
        this.f4435b = str2;
        this.f4436c = str3;
        this.f4437d = str4;
        this.f4438e = arrayList;
        this.f4439f = str5;
        this.f4440g = url;
        this.f4441h = j;
        this.f4442i = str6;
        this.j = arrayList2;
    }

    public final String a() {
        return this.f4442i;
    }

    public final String b() {
        return this.f4435b;
    }

    public final List c() {
        return this.f4438e;
    }

    public final String d() {
        return this.f4434a;
    }

    public final String e() {
        return this.f4437d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne)) {
            return false;
        }
        ne neVar = (ne) obj;
        return this.f4434a.equals(neVar.f4434a) && this.f4435b.equals(neVar.f4435b) && this.f4436c.equals(neVar.f4436c) && this.f4437d.equals(neVar.f4437d) && this.f4438e.equals(neVar.f4438e) && this.f4439f.equals(neVar.f4439f) && kotlin.jvm.internal.m.a(this.f4440g, neVar.f4440g) && this.f4441h == neVar.f4441h && this.f4442i.equals(neVar.f4442i) && this.j.equals(neVar.j);
    }

    public final String f() {
        return this.f4440g;
    }

    public final int hashCode() {
        return this.j.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d((this.f4438e.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4434a.hashCode() * 31, 31, this.f4435b), 31, this.f4436c), 31, this.f4437d)) * 31, 31, this.f4439f), 31, this.f4440g), this.f4441h, 31), 31, this.f4442i);
    }

    public final String toString() {
        return "PluginVersion(project=" + this.f4434a + ", id=" + this.f4435b + ", number=" + this.f4436c + ", published=" + this.f4437d + ", platforms=" + this.f4438e + ", filename=" + this.f4439f + ", url=" + this.f4440g + ", size=" + this.f4441h + ", hash=" + this.f4442i + ", dependencies=" + this.j + ')';
    }
}
