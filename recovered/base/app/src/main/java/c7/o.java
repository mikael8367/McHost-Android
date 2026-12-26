package c7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3041a;

    public o(r rVar) {
        z zVar = z.f3066a;
        this.f3041a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        if (!this.f3041a.equals(((o) ((a0) obj)).f3041a)) {
            return false;
        }
        Object obj2 = z.f3066a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.f3041a.hashCode() ^ 1000003) * 1000003) ^ z.f3066a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f3041a + ", productIdOrigin=" + z.f3066a + "}";
    }
}
