package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4792b;

    public rj(String originalBackup, int i4) {
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f4791a = originalBackup;
        this.f4792b = i4;
    }

    public final String a() {
        return this.f4791a;
    }

    public final int b() {
        return this.f4792b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj)) {
            return false;
        }
        rj rjVar = (rj) obj;
        return kotlin.jvm.internal.m.a(this.f4791a, rjVar.f4791a) && this.f4792b == rjVar.f4792b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + com.google.android.recaptcha.internal.a.u(1, com.google.android.recaptcha.internal.a.u(1, s.f0.f(com.google.android.recaptcha.internal.a.u(this.f4792b, com.google.android.recaptcha.internal.a.d(1766161110, 31, this.f4791a), 31), 31, true), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=reviewed-stacc-153-original-field-annotation, originalSha256=12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f, resultSha256=e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649, originalBackup=");
        sb2.append(this.f4791a);
        sb2.append(", originalJarCount=");
        return l.c.f(this.f4792b, ", otherOriginalJarsUnchanged=true, changedClasses=1, changedAnnotations=1, bytecodeChanged=false)", sb2);
    }
}
