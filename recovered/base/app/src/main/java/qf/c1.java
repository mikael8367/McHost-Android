package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f30558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30559d;

    public c1(boolean z2, boolean z8, m mVar, boolean z10) {
        this.f30556a = z2;
        this.f30557b = z8;
        this.f30558c = mVar;
        this.f30559d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f30556a == c1Var.f30556a && this.f30557b == c1Var.f30557b && this.f30558c == c1Var.f30558c && this.f30559d == c1Var.f30559d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30559d) + ((this.f30558c.hashCode() + s.f0.f(Boolean.hashCode(this.f30556a) * 31, 31, this.f30557b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AlreadySubscribed(suspended=");
        sb2.append(this.f30556a);
        sb2.append(", unconfirmed=");
        sb2.append(this.f30557b);
        sb2.append(", reason=");
        sb2.append(this.f30558c);
        sb2.append(", switchWanted=");
        return l.c.o(sb2, this.f30559d, ')');
    }
}
