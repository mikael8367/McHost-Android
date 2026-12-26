package yd;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xd.b f36580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xd.b f36581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xd.c f36582c;

    public a(xd.b bVar, xd.b bVar2, xd.c cVar) {
        this.f36580a = bVar;
        this.f36581b = bVar2;
        this.f36582c = cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f36580a, aVar.f36580a) && Objects.equals(this.f36581b, aVar.f36581b) && Objects.equals(this.f36582c, aVar.f36582c);
    }

    public final int hashCode() {
        return (Objects.hashCode(this.f36580a) ^ Objects.hashCode(this.f36581b)) ^ Objects.hashCode(this.f36582c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f36580a);
        sb2.append(" , ");
        sb2.append(this.f36581b);
        sb2.append(" : ");
        xd.c cVar = this.f36582c;
        sb2.append(cVar == null ? "null" : Integer.valueOf(cVar.f35919a));
        sb2.append(" ]");
        return sb2.toString();
    }
}
