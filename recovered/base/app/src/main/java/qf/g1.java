package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30655b;

    public g1(String str, String str2) {
        this.f30654a = str;
        this.f30655b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return kotlin.jvm.internal.m.a(this.f30654a, g1Var.f30654a) && kotlin.jvm.internal.m.a(this.f30655b, g1Var.f30655b);
    }

    public final int hashCode() {
        return this.f30655b.hashCode() + (this.f30654a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Switch(oldToken=");
        sb2.append(this.f30654a);
        sb2.append(", fromPeriod=");
        return l.c.m(sb2, this.f30655b, ')');
    }
}
