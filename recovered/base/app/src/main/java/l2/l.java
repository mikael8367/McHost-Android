package l2;

import d1.k0;
import d1.o0;
import d1.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static o a(d1.q qVar, float f10) {
        m mVar = m.f26521a;
        if (qVar == null) {
            return mVar;
        }
        if (!(qVar instanceof o0)) {
            if (qVar instanceof k0) {
                return new b((k0) qVar, f10);
            }
            throw new bb.m(false);
        }
        long jC = ((o0) qVar).f19337a;
        if (!Float.isNaN(f10) && f10 < 1.0f) {
            jC = u.c(u.e(jC) * f10, jC);
        }
        return jC != u.f19349g ? new c(jC) : mVar;
    }
}
