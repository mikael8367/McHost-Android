package tg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f33017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33018b;

    public i(Boolean bool, long j) {
        this.f33017a = bool;
        this.f33018b = j;
    }

    public final long a() {
        return this.f33018b;
    }

    public final Object b() {
        return this.f33017a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f33017a.equals(iVar.f33017a)) {
                long j = iVar.f33018b;
                g gVar = a.f33001b;
                return this.f33018b == j;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f33017a.hashCode() * 31;
        g gVar = a.f33001b;
        return Long.hashCode(this.f33018b) + iHashCode;
    }

    public final String toString() {
        return "TimedValue(value=" + this.f33017a + ", duration=" + ((Object) a.i(this.f33018b)) + ')';
    }
}
