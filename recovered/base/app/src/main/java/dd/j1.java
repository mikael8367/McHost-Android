package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public static final i1 Companion = new i1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19639c;

    public /* synthetic */ j1(int i4, long j, long j10, long j11) {
        if (1 != (i4 & 1)) {
            jh.k.a(i4, 1, h1.f19611a.i());
            throw null;
        }
        this.f19637a = j;
        this.f19638b = (i4 & 2) == 0 ? ((long) 1000) * j : j10;
        if ((i4 & 4) == 0) {
            this.f19639c = j / ((long) 1000);
        } else {
            this.f19639c = j11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && this.f19637a == ((j1) obj).f19637a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19637a);
    }

    public final String toString() {
        return s.f0.p(new StringBuilder("Time(ms="), this.f19637a, ')');
    }

    public j1(long j) {
        this.f19637a = j;
        long j10 = 1000;
        this.f19638b = j * j10;
        this.f19639c = j / j10;
    }
}
