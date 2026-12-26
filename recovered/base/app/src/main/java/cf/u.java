package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4956b;

    public u(String originalBackup, int i4) {
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f4955a = originalBackup;
        this.f4956b = i4;
    }

    public final String a() {
        return this.f4955a;
    }

    public final int b() {
        return this.f4956b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.m.a(this.f4955a, uVar.f4955a) && this.f4956b == uVar.f4956b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + com.google.android.recaptcha.internal.a.u(14, com.google.android.recaptcha.internal.a.u(13, s.f0.f(com.google.android.recaptcha.internal.a.u(this.f4956b, com.google.android.recaptcha.internal.a.d(1047227007, 31, this.f4955a), 31), 31, true), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=author-besmirchment-1201-2-common-annotations, originalSha256=310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83, resultSha256=9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3, originalBackup=");
        sb2.append(this.f4955a);
        sb2.append(", originalJarCount=");
        return l.c.f(this.f4956b, ", otherOriginalJarsUnchanged=true, changedClasses=13, changedAnnotations=14, bytecodeChanged=false)", sb2);
    }
}
