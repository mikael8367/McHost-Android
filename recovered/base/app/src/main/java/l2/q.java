package l2;

import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f26527c = new q(g1.j(0), g1.j(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26529b;

    public q(long j, long j10) {
        this.f26528a = j;
        this.f26529b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return m2.n.a(this.f26528a, qVar.f26528a) && m2.n.a(this.f26529b, qVar.f26529b);
    }

    public final int hashCode() {
        m2.o[] oVarArr = m2.n.f28122b;
        return Long.hashCode(this.f26529b) + (Long.hashCode(this.f26528a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) m2.n.d(this.f26528a)) + ", restLine=" + ((Object) m2.n.d(this.f26529b)) + ')';
    }
}
