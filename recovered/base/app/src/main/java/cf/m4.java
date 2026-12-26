package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4307b;

    public m4(String relativePath, String sha256Hex) {
        kotlin.jvm.internal.m.f(relativePath, "relativePath");
        kotlin.jvm.internal.m.f(sha256Hex, "sha256Hex");
        this.f4306a = relativePath;
        this.f4307b = sha256Hex;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return kotlin.jvm.internal.m.a(this.f4306a, m4Var.f4306a) && kotlin.jvm.internal.m.a(this.f4307b, m4Var.f4307b);
    }

    public final int hashCode() {
        return this.f4307b.hashCode() + (this.f4306a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreparedPaperclipFile(relativePath=");
        sb2.append(this.f4306a);
        sb2.append(", sha256Hex=");
        return l.c.m(sb2, this.f4307b, ')');
    }
}
