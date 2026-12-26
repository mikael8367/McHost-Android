package a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f267c;

    public a(Object obj, d dVar, b bVar) {
        this.f265a = obj;
        this.f266b = dVar;
        this.f267c = bVar;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            b bVar2 = aVar.f267c;
            if (this.f265a.equals(aVar.f265a) && this.f266b.equals(aVar.f266b) && ((bVar = this.f267c) != null ? bVar.equals(bVar2) : bVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f265a.hashCode()) * 1000003) ^ this.f266b.hashCode()) * 1000003;
        b bVar = this.f267c;
        return (iHashCode ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f265a + ", priority=" + this.f266b + ", productData=" + this.f267c + ", eventContext=null}";
    }
}
