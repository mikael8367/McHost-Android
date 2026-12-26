package bb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f2255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2256b;

    public j(u uVar, boolean z2) {
        this.f2255a = uVar;
        this.f2256b = z2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (jVar.f2255a.equals(this.f2255a) && jVar.f2256b == this.f2256b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2255a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f2256b).hashCode();
    }
}
