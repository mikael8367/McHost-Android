package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19943b;

    public j1(String str, String message) {
        kotlin.jvm.internal.m.f(message, "message");
        this.f19942a = str;
        this.f19943b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return kotlin.jvm.internal.m.a(this.f19942a, j1Var.f19942a) && kotlin.jvm.internal.m.a(this.f19943b, j1Var.f19943b);
    }

    public final int hashCode() {
        return this.f19943b.hashCode() + (this.f19942a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerCrashHint(bootStatus=");
        sb2.append(this.f19942a);
        sb2.append(", message=");
        return l.c.m(sb2, this.f19943b, ')');
    }
}
