package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30940d;

    public p5(String name, long j, long j10, int i4) {
        kotlin.jvm.internal.m.f(name, "name");
        this.f30937a = name;
        this.f30938b = j;
        this.f30939c = i4;
        this.f30940d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5)) {
            return false;
        }
        p5 p5Var = (p5) obj;
        return kotlin.jvm.internal.m.a(this.f30937a, p5Var.f30937a) && this.f30938b == p5Var.f30938b && this.f30939c == p5Var.f30939c && this.f30940d == p5Var.f30940d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30940d) + com.google.android.recaptcha.internal.a.u(this.f30939c, s.f0.g(this.f30937a.hashCode() * 31, this.f30938b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Player(name=");
        sb2.append(this.f30937a);
        sb2.append(", playedMs=");
        sb2.append(this.f30938b);
        sb2.append(", joins=");
        sb2.append(this.f30939c);
        sb2.append(", lastSeen=");
        return s.f0.p(sb2, this.f30940d, ')');
    }
}
