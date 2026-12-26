package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4061f;

    public jb(String str, long j, String sha512, String sha1, List list, String str2) {
        kotlin.jvm.internal.m.f(sha512, "sha512");
        kotlin.jvm.internal.m.f(sha1, "sha1");
        this.f4056a = str;
        this.f4057b = j;
        this.f4058c = sha512;
        this.f4059d = sha1;
        this.f4060e = list;
        this.f4061f = str2;
    }

    public static jb a(jb jbVar, long j, int i4) {
        String str = jbVar.f4056a;
        if ((i4 & 2) != 0) {
            j = jbVar.f4057b;
        }
        long j10 = j;
        String sha512 = jbVar.f4058c;
        String sha1 = jbVar.f4059d;
        List list = jbVar.f4060e;
        String str2 = (i4 & 32) != 0 ? jbVar.f4061f : "required";
        jbVar.getClass();
        kotlin.jvm.internal.m.f(sha512, "sha512");
        kotlin.jvm.internal.m.f(sha1, "sha1");
        return new jb(str, j10, sha512, sha1, list, str2);
    }

    public final long b() {
        return this.f4057b;
    }

    public final String c() {
        return this.f4056a;
    }

    public final String d() {
        return this.f4061f;
    }

    public final String e() {
        return this.f4058c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb)) {
            return false;
        }
        jb jbVar = (jb) obj;
        return kotlin.jvm.internal.m.a(this.f4056a, jbVar.f4056a) && this.f4057b == jbVar.f4057b && kotlin.jvm.internal.m.a(this.f4058c, jbVar.f4058c) && kotlin.jvm.internal.m.a(this.f4059d, jbVar.f4059d) && kotlin.jvm.internal.m.a(this.f4060e, jbVar.f4060e) && kotlin.jvm.internal.m.a(this.f4061f, jbVar.f4061f);
    }

    public final List f() {
        return this.f4060e;
    }

    public final int hashCode() {
        return this.f4061f.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4060e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(this.f4056a.hashCode() * 31, this.f4057b, 31), 31, this.f4058c), 31, this.f4059d), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MrpackFile(path=");
        sb2.append(this.f4056a);
        sb2.append(", bytes=");
        sb2.append(this.f4057b);
        sb2.append(", sha512=");
        sb2.append(this.f4058c);
        sb2.append(", sha1=");
        sb2.append(this.f4059d);
        sb2.append(", urls=");
        sb2.append(this.f4060e);
        sb2.append(", server=");
        return l.c.m(sb2, this.f4061f, ')');
    }
}
