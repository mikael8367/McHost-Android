package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19580d;

    public f0(int i4, int i10, String str, boolean z2) {
        this.f19577a = str;
        this.f19578b = i4;
        this.f19579c = i10;
        this.f19580d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.m.a(this.f19577a, f0Var.f19577a) && this.f19578b == f0Var.f19578b && this.f19579c == f0Var.f19579c && this.f19580d == f0Var.f19580d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19580d) + com.google.android.recaptcha.internal.a.u(this.f19579c, com.google.android.recaptcha.internal.a.u(this.f19578b, this.f19577a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f19577a);
        sb2.append(", pid=");
        sb2.append(this.f19578b);
        sb2.append(", importance=");
        sb2.append(this.f19579c);
        sb2.append(", isDefaultProcess=");
        return l.c.o(sb2, this.f19580d, ')');
    }
}
