package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25651c;

    public g0(String str, String str2, String str3) {
        this.f25649a = str;
        this.f25650b = str2;
        this.f25651c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t1) {
            g0 g0Var = (g0) ((t1) obj);
            if (this.f25649a.equals(g0Var.f25649a) && this.f25650b.equals(g0Var.f25650b) && this.f25651c.equals(g0Var.f25651c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f25649a.hashCode() ^ 1000003) * 1000003) ^ this.f25650b.hashCode()) * 1000003) ^ this.f25651c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f25649a);
        sb2.append(", libraryName=");
        sb2.append(this.f25650b);
        sb2.append(", buildId=");
        return l.c.n(sb2, this.f25651c, "}");
    }
}
