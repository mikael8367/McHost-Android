package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25661b;

    public h0(String str, String str2) {
        this.f25660a = str;
        this.f25661b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v1) {
            h0 h0Var = (h0) ((v1) obj);
            if (this.f25660a.equals(h0Var.f25660a) && this.f25661b.equals(h0Var.f25661b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25660a.hashCode() ^ 1000003) * 1000003) ^ this.f25661b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f25660a);
        sb2.append(", value=");
        return l.c.n(sb2, this.f25661b, "}");
    }
}
