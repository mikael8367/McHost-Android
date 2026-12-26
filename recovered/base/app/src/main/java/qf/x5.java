package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x5 f31128d = new x5(false, false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31131c;

    public x5(boolean z2, boolean z8, boolean z10) {
        this.f31129a = z2;
        this.f31130b = z8;
        this.f31131c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5)) {
            return false;
        }
        x5 x5Var = (x5) obj;
        return this.f31129a == x5Var.f31129a && this.f31130b == x5Var.f31130b && this.f31131c == x5Var.f31131c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31131c) + s.f0.f(Boolean.hashCode(this.f31129a) * 31, 31, this.f31130b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionVerifyAnswer(definite=");
        sb2.append(this.f31129a);
        sb2.append(", premium=");
        sb2.append(this.f31130b);
        sb2.append(", serverAcknowledged=");
        return l.c.o(sb2, this.f31131c, ')');
    }
}
