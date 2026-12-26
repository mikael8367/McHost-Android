package xc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35905b;

    public a(String str, String str2) {
        this.f35904a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f35905b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f35904a.equals(aVar.f35904a) && this.f35905b.equals(aVar.f35905b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f35904a.hashCode() ^ 1000003) * 1000003) ^ this.f35905b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f35904a);
        sb2.append(", version=");
        return l.c.n(sb2, this.f35905b, "}");
    }
}
