package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f4827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4829c;

    public s8(u8 u8Var, String str, String str2) {
        this.f4827a = u8Var;
        this.f4828b = str;
        this.f4829c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8)) {
            return false;
        }
        s8 s8Var = (s8) obj;
        return this.f4827a == s8Var.f4827a && kotlin.jvm.internal.m.a(this.f4828b, s8Var.f4828b) && kotlin.jvm.internal.m.a(this.f4829c, s8Var.f4829c);
    }

    public final int hashCode() {
        return this.f4829c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4827a.hashCode() * 31, 31, this.f4828b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Plan(source=");
        sb2.append(this.f4827a);
        sb2.append(", projectId=");
        sb2.append(this.f4828b);
        sb2.append(", releaseId=");
        return l.c.m(sb2, this.f4829c, ')');
    }
}
