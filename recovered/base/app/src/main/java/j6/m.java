package j6;

import g6.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f24868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6.f f24870c;

    public m(n nVar, String str, g6.f fVar) {
        this.f24868a = nVar;
        this.f24869b = str;
        this.f24870c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.a(this.f24868a, mVar.f24868a) && kotlin.jvm.internal.m.a(this.f24869b, mVar.f24869b) && this.f24870c == mVar.f24870c;
    }

    public final int hashCode() {
        int iHashCode = this.f24868a.hashCode() * 31;
        String str = this.f24869b;
        return this.f24870c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
