package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3547e;

    public dg(int i4, String str, String str2, String str3, String resource) {
        kotlin.jvm.internal.m.f(resource, "resource");
        this.f3543a = str;
        this.f3544b = str2;
        this.f3545c = str3;
        this.f3546d = i4;
        this.f3547e = resource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg)) {
            return false;
        }
        dg dgVar = (dg) obj;
        return this.f3543a.equals(dgVar.f3543a) && this.f3544b.equals(dgVar.f3544b) && this.f3545c.equals(dgVar.f3545c) && this.f3546d == dgVar.f3546d && kotlin.jvm.internal.m.a(this.f3547e, dgVar.f3547e);
    }

    public final int hashCode() {
        return this.f3547e.hashCode() + com.google.android.recaptcha.internal.a.u(this.f3546d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3543a.hashCode() * 31, 31, this.f3544b), 31, this.f3545c), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassPatch(path=");
        sb2.append(this.f3543a);
        sb2.append(", originalClassHash=");
        sb2.append(this.f3544b);
        sb2.append(", patchHash=");
        sb2.append(this.f3545c);
        sb2.append(", patchBytes=");
        sb2.append(this.f3546d);
        sb2.append(", resource=");
        return l.c.m(sb2, this.f3547e, ')');
    }
}
