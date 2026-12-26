package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20073b;

    public o(int i4, String body) {
        kotlin.jvm.internal.m.f(body, "body");
        this.f20072a = i4;
        this.f20073b = body;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f20072a == oVar.f20072a && kotlin.jvm.internal.m.a(this.f20073b, oVar.f20073b);
    }

    public final int hashCode() {
        return this.f20073b.hashCode() + (Integer.hashCode(this.f20072a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Reply(status=");
        sb2.append(this.f20072a);
        sb2.append(", body=");
        return l.c.m(sb2, this.f20073b, ')');
    }
}
