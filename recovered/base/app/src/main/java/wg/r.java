package wg;

import kotlin.jvm.internal.d0;
import s.f0;
import ug.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends h {
    public final a G;

    public r(int i4, a aVar) {
        super(i4);
        this.G = aVar;
        if (aVar != a.f35065a) {
            if (i4 < 1) {
                throw new IllegalArgumentException(f0.n("Buffered channel capacity must be at least 1, but ", i4, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + d0.a(h.class).c() + " instead").toString());
        }
    }

    public final Object K(Object obj, boolean z2) {
        a aVar = this.G;
        a aVar2 = a.f35067c;
        vf.r rVar = vf.r.f34459a;
        if (aVar == aVar2) {
            Object objF = super.f(obj);
            return (!(objF instanceof n) || (objF instanceof m)) ? objF : rVar;
        }
        Object obj2 = j.f35090d;
        p pVar = (p) h.f35084f.get(this);
        while (true) {
            long andIncrement = h.f35080b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zV = v(false, andIncrement);
            int i4 = j.f35088b;
            long j10 = i4;
            long j11 = j / j10;
            int i10 = (int) (j % j10);
            if (pVar.f37551c != j11) {
                p pVarC = h.c(this, j11, pVar);
                if (pVarC != null) {
                    pVar = pVarC;
                } else if (zV) {
                    return new m(s());
                }
            }
            int iH = h.h(this, pVar, i10, obj, j, obj2, zV);
            if (iH == 0) {
                pVar.a();
                return rVar;
            }
            if (iH != 1) {
                if (iH != 2) {
                    if (iH == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iH == 4) {
                        if (j < h.f35081c.get(this)) {
                            pVar.a();
                        }
                        return new m(s());
                    }
                    if (iH == 5) {
                        pVar.a();
                    }
                } else {
                    if (zV) {
                        pVar.i();
                        return new m(s());
                    }
                    l2 l2Var = obj2 instanceof l2 ? (l2) obj2 : null;
                    if (l2Var != null) {
                        l2Var.a(pVar, i10 + i4);
                    }
                    m((pVar.f37551c * j10) + ((long) i10));
                }
            }
            return rVar;
        }
    }

    @Override // wg.h, wg.x
    public final Object f(Object obj) {
        return K(obj, false);
    }

    @Override // wg.h, wg.x
    public final Object g(ag.c cVar, Object obj) throws Throwable {
        if (K(obj, true) instanceof m) {
            throw s();
        }
        return vf.r.f34459a;
    }

    @Override // wg.h
    public final boolean y() {
        return this.G == a.f35066b;
    }
}
