package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2390b;

    public d(String str, String str2) {
        this.f2389a = str;
        this.f2390b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f2389a, dVar.f2389a) && kotlin.jvm.internal.m.a(this.f2390b, dVar.f2390b);
    }

    public final int hashCode() {
        return this.f2390b.hashCode() + (this.f2389a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExistingRemoteInvite(id=");
        sb2.append(this.f2389a);
        sb2.append(", description=");
        return l.c.m(sb2, this.f2390b, ')');
    }
}
