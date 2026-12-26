package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f19641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f19642c;

    public k(j jVar, j jVar2, double d10) {
        this.f19640a = jVar;
        this.f19641b = jVar2;
        this.f19642c = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f19640a == kVar.f19640a && this.f19641b == kVar.f19641b && Double.compare(this.f19642c, kVar.f19642c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f19642c) + ((this.f19641b.hashCode() + (this.f19640a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f19640a + ", crashlytics=" + this.f19641b + ", sessionSamplingRate=" + this.f19642c + ')';
    }
}
