package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25696b;

    public k1(String str, String str2) {
        this.f25695a = str;
        this.f25696b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n2) {
            k1 k1Var = (k1) ((n2) obj);
            if (this.f25695a.equals(k1Var.f25695a) && this.f25696b.equals(k1Var.f25696b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25695a.hashCode() ^ 1000003) * 1000003) ^ this.f25696b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f25695a);
        sb2.append(", variantId=");
        return l.c.n(sb2, this.f25696b, "}");
    }
}
