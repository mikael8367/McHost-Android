package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v4 f4979c;

    public u4(String str, String str2, v4 kind) {
        kotlin.jvm.internal.m.f(kind, "kind");
        this.f4977a = str;
        this.f4978b = str2;
        this.f4979c = kind;
    }

    public final v4 a() {
        return this.f4979c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) obj;
        return kotlin.jvm.internal.m.a(this.f4977a, u4Var.f4977a) && kotlin.jvm.internal.m.a(this.f4978b, u4Var.f4978b) && this.f4979c == u4Var.f4979c;
    }

    public final int hashCode() {
        return this.f4979c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4977a.hashCode() * 31, 31, this.f4978b);
    }

    public final String toString() {
        return "Condition(id=" + this.f4977a + ", range=" + this.f4978b + ", kind=" + this.f4979c + ')';
    }
}
