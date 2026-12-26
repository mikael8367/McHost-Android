package a0;

import cf.rc;
import q1.r;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends a implements d {
    public final v.l L;
    public final r1.i M;

    public n(v.l lVar) {
        this.L = lVar;
        r1.i iVar = new r1.i(c.f6a);
        iVar.f31235f.setValue(this);
        this.M = iVar;
    }

    public static final c1.d z0(n nVar, r rVar, kg.a aVar) {
        c1.d dVar;
        r rVar2 = nVar.K;
        if (rVar2 == null || !rVar2.i()) {
            rVar2 = null;
        }
        if (rVar2 != null) {
            if (!rVar.i()) {
                rVar = null;
            }
            if (rVar != null && (dVar = (c1.d) aVar.invoke()) != null) {
                c1.d dVarY = rVar2.y(rVar, false);
                return dVar.g(d9.a.a(dVarY.f2942a, dVarY.f2943b));
            }
        }
        return null;
    }

    @Override // r1.e
    public final rc R() {
        return this.M;
    }

    @Override // a0.d
    public final Object h0(r rVar, kg.a aVar, cg.c cVar) {
        Object objM = e0.m(new l(this, rVar, aVar, new m(this, rVar, aVar), null), cVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }
}
