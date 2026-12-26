package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5104c;

    public vf(String classPath, String originalClassSha256, String patchClassSha256) {
        kotlin.jvm.internal.m.f(classPath, "classPath");
        kotlin.jvm.internal.m.f(originalClassSha256, "originalClassSha256");
        kotlin.jvm.internal.m.f(patchClassSha256, "patchClassSha256");
        this.f5102a = classPath;
        this.f5103b = originalClassSha256;
        this.f5104c = patchClassSha256;
    }

    public final String a() {
        return this.f5102a;
    }

    public final String b() {
        return this.f5103b;
    }

    public final String c() {
        return this.f5104c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vf)) {
            return false;
        }
        vf vfVar = (vf) obj;
        return kotlin.jvm.internal.m.a(this.f5102a, vfVar.f5102a) && kotlin.jvm.internal.m.a(this.f5103b, vfVar.f5103b) && kotlin.jvm.internal.m.a(this.f5104c, vfVar.f5104c);
    }

    public final int hashCode() {
        return this.f5104c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f5102a.hashCode() * 31, 31, this.f5103b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassEvidence(classPath=");
        sb2.append(this.f5102a);
        sb2.append(", originalClassSha256=");
        sb2.append(this.f5103b);
        sb2.append(", patchClassSha256=");
        return l.c.m(sb2, this.f5104c, ')');
    }
}
