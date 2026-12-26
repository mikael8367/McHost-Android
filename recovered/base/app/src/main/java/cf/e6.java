package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f6 f3579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d6 f3581c;

    public e6(f6 f6Var, boolean z2, d6 d6Var) {
        this.f3579a = f6Var;
        this.f3580b = z2;
        this.f3581c = d6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) obj;
        return kotlin.jvm.internal.m.a(this.f3579a, e6Var.f3579a) && this.f3580b == e6Var.f3580b && kotlin.jvm.internal.m.a(this.f3581c, e6Var.f3581c);
    }

    public final int hashCode() {
        f6 f6Var = this.f3579a;
        int iF = s.f0.f((f6Var == null ? 0 : f6Var.hashCode()) * 31, 31, this.f3580b);
        d6 d6Var = this.f3581c;
        return iF + (d6Var != null ? d6Var.hashCode() : 0);
    }

    public final String toString() {
        return "Outcome(repaired=" + this.f3579a + ", profileChanged=" + this.f3580b + ", hint=" + this.f3581c + ')';
    }
}
