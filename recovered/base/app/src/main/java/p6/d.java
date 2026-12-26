package p6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q6.h f29652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q6.f f29653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s6.e f29654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q6.d f29655d;

    public d(q6.h hVar, q6.f fVar, s6.e eVar, q6.d dVar) {
        this.f29652a = hVar;
        this.f29653b = fVar;
        this.f29654c = eVar;
        this.f29655d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f29652a, dVar.f29652a) && this.f29653b == dVar.f29653b && kotlin.jvm.internal.m.a(this.f29654c, dVar.f29654c) && this.f29655d == dVar.f29655d;
    }

    public final int hashCode() {
        q6.h hVar = this.f29652a;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        q6.f fVar = this.f29653b;
        int iHashCode2 = (iHashCode + (fVar != null ? fVar.hashCode() : 0)) * 28629151;
        s6.e eVar = this.f29654c;
        int iHashCode3 = (iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31;
        q6.d dVar = this.f29655d;
        return (iHashCode3 + (dVar != null ? dVar.hashCode() : 0)) * 887503681;
    }
}
