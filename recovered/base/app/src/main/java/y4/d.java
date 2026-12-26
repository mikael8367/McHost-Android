package y4;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36491c;

    public d(int i4, long j, long j10) {
        this.f36489a = j;
        this.f36490b = j10;
        this.f36491c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f36489a == dVar.f36489a && this.f36490b == dVar.f36490b && this.f36491c == dVar.f36491c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36491c) + f0.g(Long.hashCode(this.f36489a) * 31, this.f36490b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TaxonomyVersion=");
        sb2.append(this.f36489a);
        sb2.append(", ModelVersion=");
        sb2.append(this.f36490b);
        sb2.append(", TopicCode=");
        return l.c.h("Topic { ", l.c.f(this.f36491c, " }", sb2));
    }
}
