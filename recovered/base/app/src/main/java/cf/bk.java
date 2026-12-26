package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3328d;

    public bk(File file, int i4, String originalSha256, String derivedSha256) {
        kotlin.jvm.internal.m.f(originalSha256, "originalSha256");
        kotlin.jvm.internal.m.f(derivedSha256, "derivedSha256");
        this.f3325a = file;
        this.f3326b = i4;
        this.f3327c = originalSha256;
        this.f3328d = derivedSha256;
    }

    public final String a() {
        return this.f3328d;
    }

    public final String b() {
        return this.f3327c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk)) {
            return false;
        }
        bk bkVar = (bk) obj;
        return kotlin.jvm.internal.m.a(this.f3325a, bkVar.f3325a) && this.f3326b == bkVar.f3326b && kotlin.jvm.internal.m.a(this.f3327c, bkVar.f3327c) && kotlin.jvm.internal.m.a(this.f3328d, bkVar.f3328d);
    }

    public final int hashCode() {
        return this.f3328d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f3326b, this.f3325a.hashCode() * 31, 31), 31, this.f3327c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Recovery(archive=");
        sb2.append(this.f3325a);
        sb2.append(", correctedEntries=");
        sb2.append(this.f3326b);
        sb2.append(", originalSha256=");
        sb2.append(this.f3327c);
        sb2.append(", derivedSha256=");
        return l.c.m(sb2, this.f3328d, ')');
    }
}
