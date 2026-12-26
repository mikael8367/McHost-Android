package k7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.i f25481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.h f25482c;

    public b(long j, d7.i iVar, d7.h hVar) {
        this.f25480a = j;
        this.f25481b = iVar;
        this.f25482c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f25480a == bVar.f25480a && this.f25481b.equals(bVar.f25481b) && this.f25482c.equals(bVar.f25482c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f25480a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f25481b.hashCode()) * 1000003) ^ this.f25482c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f25480a + ", transportContext=" + this.f25481b + ", event=" + this.f25482c + "}";
    }
}
