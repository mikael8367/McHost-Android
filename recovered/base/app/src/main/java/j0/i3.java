package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q2.z f24232a;

    public i3(q2.z zVar) {
        this.f24232a = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i3) {
            return this.f24232a == ((i3) obj).f24232a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + s.f0.f(this.f24232a.hashCode() * 31, 31, true);
    }
}
