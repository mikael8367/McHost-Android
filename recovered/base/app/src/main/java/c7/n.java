package c7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3040a;

    public n(l lVar) {
        this.f3040a = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        Object obj2 = x.f3064a;
        if (obj2.equals(obj2)) {
            return this.f3040a.equals(((n) yVar).f3040a);
        }
        return false;
    }

    public final int hashCode() {
        return ((x.f3064a.hashCode() ^ 1000003) * 1000003) ^ this.f3040a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + x.f3064a + ", androidClientInfo=" + this.f3040a + "}";
    }
}
