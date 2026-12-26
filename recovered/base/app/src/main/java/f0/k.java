package f0;

import af.x2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements q2.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f21354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f21355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21356c = c1.c.f2936b;

    public k(l lVar, p pVar) {
        this.f21354a = lVar;
        this.f21355b = pVar;
    }

    @Override // q2.x
    public final long a(m2.j jVar, long j, m2.l lVar, long j10) {
        long jA = this.f21355b.a();
        if (!d9.a.o(jA)) {
            jA = this.f21356c;
        }
        this.f21356c = jA;
        int iOrdinal = this.f21354a.ordinal();
        int i4 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                i4 = (int) (j10 >> 32);
            } else {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                i4 = ((int) (j10 >> 32)) / 2;
            }
        }
        long jA2 = cf.c1.a(x2.q(c1.c.d(jA)), x2.q(c1.c.e(jA)));
        int i10 = jVar.f28113a;
        int i11 = m2.i.f28111c;
        return cf.c1.a((i10 + ((int) (jA2 >> 32))) - i4, jVar.f28114b + ((int) (jA2 & 4294967295L)));
    }
}
