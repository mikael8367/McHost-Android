package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22412b;

    public f1(boolean z2, long j) {
        this.f22411a = j;
        this.f22412b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return this.f22411a == f1Var.f22411a && this.f22412b == f1Var.f22412b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22412b) + (Long.hashCode(this.f22411a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FreeWindowNotice(minutes=");
        sb2.append(this.f22411a);
        sb2.append(", closedEarly=");
        return l.c.o(sb2, this.f22412b, ')');
    }
}
