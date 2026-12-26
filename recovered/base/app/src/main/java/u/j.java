package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1.f f33093a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d1.d f33094b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f1.b f33095c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d1.i f33096d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f33093a, jVar.f33093a) && kotlin.jvm.internal.m.a(this.f33094b, jVar.f33094b) && kotlin.jvm.internal.m.a(this.f33095c, jVar.f33095c) && kotlin.jvm.internal.m.a(this.f33096d, jVar.f33096d);
    }

    public final int hashCode() {
        d1.f fVar = this.f33093a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        d1.d dVar = this.f33094b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        f1.b bVar = this.f33095c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        d1.i iVar = this.f33096d;
        return iHashCode3 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f33093a + ", canvas=" + this.f33094b + ", canvasDrawScope=" + this.f33095c + ", borderPath=" + this.f33096d + ')';
    }
}
