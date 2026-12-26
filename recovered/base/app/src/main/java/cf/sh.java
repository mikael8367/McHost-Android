package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4863d;

    public sh(int i4, long j, String str, String str2) {
        this.f4860a = i4;
        this.f4861b = j;
        this.f4862c = str;
        this.f4863d = str2;
    }

    public final long a() {
        return this.f4861b;
    }

    public final String b() {
        return this.f4863d;
    }

    public final int c() {
        return this.f4860a;
    }

    public final String d() {
        return this.f4862c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh)) {
            return false;
        }
        sh shVar = (sh) obj;
        return this.f4860a == shVar.f4860a && this.f4861b == shVar.f4861b && kotlin.jvm.internal.m.a(this.f4862c, shVar.f4862c) && kotlin.jvm.internal.m.a(this.f4863d, shVar.f4863d);
    }

    public final int hashCode() {
        return this.f4863d.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(Integer.hashCode(this.f4860a) * 31, this.f4861b, 31), 31, this.f4862c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(files=");
        sb2.append(this.f4860a);
        sb2.append(", bytes=");
        sb2.append(this.f4861b);
        sb2.append(", source=");
        sb2.append(this.f4862c);
        sb2.append(", destination=");
        return l.c.m(sb2, this.f4863d, ')');
    }
}
