package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19971c;

    public k1(String message, boolean z2, boolean z8) {
        kotlin.jvm.internal.m.f(message, "message");
        this.f19969a = z2;
        this.f19970b = z8;
        this.f19971c = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.f19969a == k1Var.f19969a && this.f19970b == k1Var.f19970b && kotlin.jvm.internal.m.a(this.f19971c, k1Var.f19971c);
    }

    public final int hashCode() {
        return this.f19971c.hashCode() + s.f0.f(Boolean.hashCode(this.f19969a) * 31, 31, this.f19970b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Decision(startupFailed=");
        sb2.append(this.f19969a);
        sb2.append(", unexpected=");
        sb2.append(this.f19970b);
        sb2.append(", message=");
        return l.c.m(sb2, this.f19971c, ')');
    }
}
