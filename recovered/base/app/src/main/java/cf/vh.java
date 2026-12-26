package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5114d;

    public vh(String originalBackup) {
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f5111a = "reviewed-truncated-central-directory-v1";
        this.f5112b = "c386b2ac37d46424f28470c1581e803670adf146c18f774a12c4c53109b7d20f";
        this.f5113c = "e546eef3cde0a2bdc77e5d40d43abafdf56ba9cb9ea6db4cae16079ec3dc536c";
        this.f5114d = originalBackup;
    }

    public final String a() {
        return this.f5114d;
    }

    public final String b() {
        return this.f5112b;
    }

    public final String c() {
        return this.f5111a;
    }

    public final String d() {
        return this.f5113c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) obj;
        return this.f5111a.equals(vhVar.f5111a) && this.f5112b.equals(vhVar.f5112b) && this.f5113c.equals(vhVar.f5113c) && kotlin.jvm.internal.m.a(this.f5114d, vhVar.f5114d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + s.f0.f(s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5111a.hashCode() * 31, 31, this.f5112b), 31, this.f5113c), 31, this.f5114d), 31, true), 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Proof(recipe=");
        sb2.append(this.f5111a);
        sb2.append(", originalSha256=");
        sb2.append(this.f5112b);
        sb2.append(", resultSha256=");
        sb2.append(this.f5113c);
        sb2.append(", originalBackup=");
        return l.c.n(sb2, this.f5114d, ", allEntryPayloadsUnchanged=true, bytecodeChanged=false, otherOriginalJarsUnchanged=true)");
    }
}
