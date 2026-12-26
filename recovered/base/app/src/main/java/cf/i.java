package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3945d;

    public i(String str, String str2, int i4, String str3) {
        this.f3942a = str;
        this.f3943b = str2;
        this.f3944c = i4;
        this.f3945d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.m.a(this.f3942a, iVar.f3942a) && kotlin.jvm.internal.m.a(this.f3943b, iVar.f3943b) && this.f3944c == iVar.f3944c && kotlin.jvm.internal.m.a(this.f3945d, iVar.f3945d);
    }

    public final int hashCode() {
        return this.f3945d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f3944c, com.google.android.recaptcha.internal.a.d(this.f3942a.hashCode() * 31, 31, this.f3943b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Build(project=");
        sb2.append(this.f3942a);
        sb2.append(", version=");
        sb2.append(this.f3943b);
        sb2.append(", build=");
        sb2.append(this.f3944c);
        sb2.append(", sha256=");
        return l.c.m(sb2, this.f3945d, ')');
    }
}
