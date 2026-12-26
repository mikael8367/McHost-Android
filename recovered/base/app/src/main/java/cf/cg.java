package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3427c;

    public cg(String classPath, String originalClassSha256, String patchClassSha256) {
        kotlin.jvm.internal.m.f(classPath, "classPath");
        kotlin.jvm.internal.m.f(originalClassSha256, "originalClassSha256");
        kotlin.jvm.internal.m.f(patchClassSha256, "patchClassSha256");
        this.f3425a = classPath;
        this.f3426b = originalClassSha256;
        this.f3427c = patchClassSha256;
    }

    public final String a() {
        return this.f3425a;
    }

    public final String b() {
        return this.f3426b;
    }

    public final String c() {
        return this.f3427c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg)) {
            return false;
        }
        cg cgVar = (cg) obj;
        return kotlin.jvm.internal.m.a(this.f3425a, cgVar.f3425a) && kotlin.jvm.internal.m.a(this.f3426b, cgVar.f3426b) && kotlin.jvm.internal.m.a(this.f3427c, cgVar.f3427c);
    }

    public final int hashCode() {
        return this.f3427c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f3425a.hashCode() * 31, 31, this.f3426b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassEvidence(classPath=");
        sb2.append(this.f3425a);
        sb2.append(", originalClassSha256=");
        sb2.append(this.f3426b);
        sb2.append(", patchClassSha256=");
        return l.c.m(sb2, this.f3427c, ')');
    }
}
