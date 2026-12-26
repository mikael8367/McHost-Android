package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26653c;

    public a0(String str, String str2, String str3) {
        this.f26651a = str;
        this.f26652b = str2;
        this.f26653c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.m.a(this.f26651a, a0Var.f26651a) && kotlin.jvm.internal.m.a(this.f26652b, a0Var.f26652b) && kotlin.jvm.internal.m.a(this.f26653c, a0Var.f26653c);
    }

    public final int hashCode() {
        return this.f26653c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f26651a.hashCode() * 31, 31, this.f26652b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConsoleCommandSuggestion(command=");
        sb2.append(this.f26651a);
        sb2.append(", description=");
        sb2.append(this.f26652b);
        sb2.append(", template=");
        return l.c.m(sb2, this.f26653c, ')');
    }
}
