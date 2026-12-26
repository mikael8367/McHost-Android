package o1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f28521b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28520a == aVar.f28520a && Float.compare(this.f28521b, aVar.f28521b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28521b) + (Long.hashCode(this.f28520a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f28520a);
        sb2.append(", dataPoint=");
        return l.c.k(sb2, this.f28521b, ')');
    }
}
