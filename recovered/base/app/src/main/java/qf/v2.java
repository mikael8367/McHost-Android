package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v2 implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f31058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31059d;

    public v2(boolean z2, boolean z8, m reason, boolean z10) {
        kotlin.jvm.internal.m.f(reason, "reason");
        this.f31056a = z2;
        this.f31057b = z8;
        this.f31058c = reason;
        this.f31059d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return this.f31056a == v2Var.f31056a && this.f31057b == v2Var.f31057b && this.f31058c == v2Var.f31058c && this.f31059d == v2Var.f31059d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31059d) + ((this.f31058c.hashCode() + s.f0.f(Boolean.hashCode(this.f31056a) * 31, 31, this.f31057b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AlreadySubscribed(suspended=");
        sb2.append(this.f31056a);
        sb2.append(", unconfirmed=");
        sb2.append(this.f31057b);
        sb2.append(", reason=");
        sb2.append(this.f31058c);
        sb2.append(", switchWanted=");
        return l.c.o(sb2, this.f31059d, ')');
    }
}
