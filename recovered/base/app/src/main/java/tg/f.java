package tg;

import cf.hj;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements e, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33014a;

    public /* synthetic */ f(long j) {
        this.f33014a = j;
    }

    public static long b(long j) {
        long jB = d.b();
        c unit = c.NANOSECONDS;
        m.f(unit, "unit");
        return (1 | (j - 1)) == Long.MAX_VALUE ? a.j(hj.k(j)) : hj.p(jB, j, unit);
    }

    @Override // tg.e
    public final long a() {
        return b(this.f33014a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long jK;
        f other = (f) obj;
        m.f(other, "other");
        long j = other.f33014a;
        int i4 = d.f33013b;
        c unit = c.NANOSECONDS;
        m.f(unit, "unit");
        long j10 = (j - 1) | 1;
        long j11 = this.f33014a;
        if (j10 != Long.MAX_VALUE) {
            jK = (1 | (j11 - 1)) == Long.MAX_VALUE ? hj.k(j11) : hj.p(j11, j, unit);
        } else if (j11 == j) {
            g gVar = a.f33001b;
            jK = 0;
        } else {
            jK = a.j(hj.k(j));
        }
        return a.c(jK, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f33014a == ((f) obj).f33014a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33014a);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.f33014a + ')';
    }
}
