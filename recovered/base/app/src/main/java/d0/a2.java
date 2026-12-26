package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.y f18967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q1.r f18968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q1.r f18969c;

    public a2(a2.y yVar) {
        this.f18967a = yVar;
    }

    public final long a(long j) {
        c1.d dVarY;
        q1.r rVar = this.f18968b;
        c1.d dVar = c1.d.f2941e;
        if (rVar != null) {
            if (rVar.i()) {
                q1.r rVar2 = this.f18969c;
                dVarY = rVar2 != null ? rVar2.y(rVar, true) : null;
            } else {
                dVarY = dVar;
            }
            if (dVarY != null) {
                dVar = dVarY;
            }
        }
        float fD = c1.c.d(j);
        float fD2 = dVar.f2942a;
        if (fD >= fD2) {
            float fD3 = c1.c.d(j);
            fD2 = dVar.f2944c;
            if (fD3 <= fD2) {
                fD2 = c1.c.d(j);
            }
        }
        float fE = c1.c.e(j);
        float fE2 = dVar.f2943b;
        if (fE >= fE2) {
            float fE3 = c1.c.e(j);
            fE2 = dVar.f2945d;
            if (fE3 <= fE2) {
                fE2 = c1.c.e(j);
            }
        }
        return d9.a.a(fD2, fE2);
    }

    public final int b(boolean z2, long j) {
        if (z2) {
            j = a(j);
        }
        return this.f18967a.m(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fE = c1.c.e(jD);
        a2.y yVar = this.f18967a;
        int iH = yVar.h(fE);
        return c1.c.d(jD) >= yVar.i(iH) && c1.c.d(jD) <= yVar.j(iH);
    }

    public final long d(long j) {
        q1.r rVar;
        q1.r rVar2 = this.f18968b;
        if (rVar2 == null) {
            return j;
        }
        if (!rVar2.i()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f18969c) == null) {
            return j;
        }
        q1.r rVar3 = rVar.i() ? rVar : null;
        return rVar3 == null ? j : rVar2.k(rVar3, j);
    }

    public final long e(long j) {
        q1.r rVar;
        q1.r rVar2 = this.f18968b;
        if (rVar2 == null) {
            return j;
        }
        if (!rVar2.i()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f18969c) == null) {
            return j;
        }
        q1.r rVar3 = rVar.i() ? rVar : null;
        return rVar3 == null ? j : rVar3.k(rVar2, j);
    }
}
