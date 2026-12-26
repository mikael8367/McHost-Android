package j7;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m7.a f24871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f24872b;

    public a(m7.a aVar, HashMap map) {
        this.f24871a = aVar;
        this.f24872b = map;
    }

    public final long a(a7.d dVar, long j, int i4) {
        long jB = j - this.f24871a.b();
        b bVar = (b) this.f24872b.get(dVar);
        long j10 = bVar.f24873a;
        int i10 = i4 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i10) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) i10)))), jB), bVar.f24874b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24871a.equals(aVar.f24871a) && this.f24872b.equals(aVar.f24872b);
    }

    public final int hashCode() {
        return ((this.f24871a.hashCode() ^ 1000003) * 1000003) ^ this.f24872b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f24871a + ", values=" + this.f24872b + "}";
    }
}
