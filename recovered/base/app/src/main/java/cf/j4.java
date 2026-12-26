package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4029b;

    public j4(String str, g gVar) {
        this.f4028a = str;
        this.f4029b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return kotlin.jvm.internal.m.a(this.f4028a, j4Var.f4028a) && this.f4029b == j4Var.f4029b;
    }

    public final int hashCode() {
        return this.f4029b.hashCode() + (this.f4028a.hashCode() * 31);
    }

    public final String toString() {
        return "BedrockFolderDetection(relativeBinaryPath=" + this.f4028a + ", platform=" + this.f4029b + ')';
    }
}
