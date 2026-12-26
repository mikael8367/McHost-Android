package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4008b;

    public j(String str, String str2) {
        this.f4007a = str;
        this.f4008b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f4007a, jVar.f4007a) && kotlin.jvm.internal.m.a(this.f4008b, jVar.f4008b);
    }

    public final int hashCode() {
        return this.f4008b.hashCode() + (this.f4007a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Component(project=");
        sb2.append(this.f4007a);
        sb2.append(", fileName=");
        return l.c.m(sb2, this.f4008b, ')');
    }
}
