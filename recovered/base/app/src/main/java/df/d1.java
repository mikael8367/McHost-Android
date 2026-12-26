package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f19807b;

    public d1(boolean z2, Integer num) {
        this.f19806a = z2;
        this.f19807b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f19806a == d1Var.f19806a && kotlin.jvm.internal.m.a(this.f19807b, d1Var.f19807b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19806a) * 31;
        Integer num = this.f19807b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Result(exited=" + this.f19806a + ", exitCode=" + this.f19807b + ')';
    }
}
