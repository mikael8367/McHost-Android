package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25627d;

    public e1(int i4, int i10, String str, boolean z2) {
        this.f25624a = str;
        this.f25625b = i4;
        this.f25626c = i10;
        this.f25627d = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j2) {
            e1 e1Var = (e1) ((j2) obj);
            if (this.f25624a.equals(e1Var.f25624a) && this.f25625b == e1Var.f25625b && this.f25626c == e1Var.f25626c && this.f25627d == e1Var.f25627d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f25624a.hashCode() ^ 1000003) * 1000003) ^ this.f25625b) * 1000003) ^ this.f25626c) * 1000003) ^ (this.f25627d ? 1231 : 1237);
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f25624a + ", pid=" + this.f25625b + ", importance=" + this.f25626c + ", defaultProcess=" + this.f25627d + "}";
    }
}
