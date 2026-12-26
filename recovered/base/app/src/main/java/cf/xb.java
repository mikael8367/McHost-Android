package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yb f5275b;

    public xb(String relativePath, yb ybVar) {
        kotlin.jvm.internal.m.f(relativePath, "relativePath");
        this.f5274a = relativePath;
        this.f5275b = ybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb)) {
            return false;
        }
        xb xbVar = (xb) obj;
        return kotlin.jvm.internal.m.a(this.f5274a, xbVar.f5274a) && this.f5275b == xbVar.f5275b;
    }

    public final int hashCode() {
        return this.f5275b.hashCode() + (this.f5274a.hashCode() * 31);
    }

    public final String toString() {
        return "NativeArtifact(relativePath=" + this.f5274a + ", classification=" + this.f5275b + ')';
    }
}
