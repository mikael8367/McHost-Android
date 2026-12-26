package f1;

import d1.s;
import kotlin.jvm.internal.m;
import m2.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m2.b f21503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f21504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f21505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21506d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m.a(this.f21503a, aVar.f21503a) && this.f21504b == aVar.f21504b && m.a(this.f21505c, aVar.f21505c) && c1.f.a(this.f21506d, aVar.f21506d);
    }

    public final int hashCode() {
        int iHashCode = (this.f21505c.hashCode() + ((this.f21504b.hashCode() + (this.f21503a.hashCode() * 31)) * 31)) * 31;
        long j = this.f21506d;
        int i4 = c1.f.f2956d;
        return Long.hashCode(j) + iHashCode;
    }

    public final String toString() {
        return "DrawParams(density=" + this.f21503a + ", layoutDirection=" + this.f21504b + ", canvas=" + this.f21505c + ", size=" + ((Object) c1.f.f(this.f21506d)) + ')';
    }
}
