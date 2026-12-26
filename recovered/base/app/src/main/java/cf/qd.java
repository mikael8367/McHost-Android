package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4704c;

    public qd(String str, String str2, String str3) {
        this.f4702a = str;
        this.f4703b = str2;
        this.f4704c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd)) {
            return false;
        }
        qd qdVar = (qd) obj;
        return kotlin.jvm.internal.m.a(this.f4702a, qdVar.f4702a) && kotlin.jvm.internal.m.a(this.f4703b, qdVar.f4703b) && kotlin.jvm.internal.m.a(this.f4704c, qdVar.f4704c);
    }

    public final int hashCode() {
        return this.f4704c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4702a.hashCode() * 31, 31, this.f4703b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Candidate(modrinthId=");
        sb2.append(this.f4702a);
        sb2.append(", modId=");
        sb2.append(this.f4703b);
        sb2.append(", name=");
        return l.c.m(sb2, this.f4704c, ')');
    }
}
