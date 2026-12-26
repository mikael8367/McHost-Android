package xe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f35944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f35945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Double f35946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f35947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f35948f;

    public e(long j, Double d10, Double d11, Double d12, Double d13, Integer num) {
        this.f35943a = j;
        this.f35944b = d10;
        this.f35945c = d11;
        this.f35946d = d12;
        this.f35947e = d13;
        this.f35948f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f35943a == eVar.f35943a && kotlin.jvm.internal.m.a(this.f35944b, eVar.f35944b) && kotlin.jvm.internal.m.a(this.f35945c, eVar.f35945c) && kotlin.jvm.internal.m.a(this.f35946d, eVar.f35946d) && kotlin.jvm.internal.m.a(this.f35947e, eVar.f35947e) && kotlin.jvm.internal.m.a(this.f35948f, eVar.f35948f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f35943a) * 31;
        Double d10 = this.f35944b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.f35945c;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.f35946d;
        int iHashCode4 = (iHashCode3 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.f35947e;
        int iHashCode5 = (iHashCode4 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Integer num = this.f35948f;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PerformanceSample(elapsedMs=" + this.f35943a + ", cpu=" + this.f35944b + ", rssMb=" + this.f35945c + ", tps=" + this.f35946d + ", mspt=" + this.f35947e + ", thermal=" + this.f35948f + ')';
    }
}
