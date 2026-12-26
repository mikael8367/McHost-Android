package xg;

import cf.jd;
import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36073a;

    public e1(long j) {
        this.f36073a = j;
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(("stopTimeout(" + j + " ms) cannot be negative").toString());
    }

    @Override // xg.a1
    public final g a(yg.x xVar) {
        d1 d1Var = new d1(this, null);
        int i4 = d0.f36063a;
        return k.m(new p(new yg.j(d1Var, xVar, ag.i.f965a, -2, wg.a.f35065a), new jd(2, null, 5)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e1) {
            return this.f36073a == ((e1) obj).f36073a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(Long.MAX_VALUE) + (Long.hashCode(this.f36073a) * 31);
    }

    public final String toString() {
        xf.b bVar = new xf.b(2);
        long j = this.f36073a;
        if (j > 0) {
            bVar.add("stopTimeout=" + j + "ms");
        }
        return l.c.m(new StringBuilder("SharingStarted.WhileSubscribed("), wf.m.s0(th.g(bVar), null, null, null, null, 63), ')');
    }
}
