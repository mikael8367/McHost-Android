package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25755d;

    public n1(String str, int i4, String str2, boolean z2) {
        this.f25752a = i4;
        this.f25753b = str;
        this.f25754c = str2;
        this.f25755d = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2) {
            n1 n1Var = (n1) ((r2) obj);
            if (this.f25752a == n1Var.f25752a && this.f25753b.equals(n1Var.f25753b) && this.f25754c.equals(n1Var.f25754c) && this.f25755d == n1Var.f25755d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f25752a ^ 1000003) * 1000003) ^ this.f25753b.hashCode()) * 1000003) ^ this.f25754c.hashCode()) * 1000003) ^ (this.f25755d ? 1231 : 1237);
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f25752a + ", version=" + this.f25753b + ", buildVersion=" + this.f25754c + ", jailbroken=" + this.f25755d + "}";
    }
}
