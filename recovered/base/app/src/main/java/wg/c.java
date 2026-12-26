package wg;

import cf.hj;
import cf.n5;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ug.e0;
import ug.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35069a = j.f35101p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ug.m f35070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f35071c;

    public c(h hVar) {
        this.f35071c = hVar;
    }

    @Override // ug.l2
    public final void a(zg.r rVar, int i4) {
        ug.m mVar = this.f35070b;
        if (mVar != null) {
            mVar.a(rVar, i4);
        }
    }

    public final Object b(cg.c cVar) throws Throwable {
        p pVarO;
        Object obj = this.f35069a;
        boolean z2 = true;
        if (obj == j.f35101p || obj == j.f35097l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.C;
            h hVar = this.f35071c;
            p pVar = (p) atomicReferenceFieldUpdater.get(hVar);
            while (!hVar.w()) {
                long andIncrement = h.f35081c.getAndIncrement(hVar);
                long j = j.f35088b;
                long j10 = andIncrement / j;
                int i4 = (int) (andIncrement % j);
                if (pVar.f37551c != j10) {
                    pVarO = hVar.o(j10, pVar);
                    if (pVarO == null) {
                        continue;
                    }
                } else {
                    pVarO = pVar;
                }
                Object objH = hVar.H(pVarO, i4, andIncrement, null);
                ea.r rVar = j.f35098m;
                if (objH == rVar) {
                    throw new IllegalStateException("unreachable");
                }
                ea.r rVar2 = j.f35100o;
                if (objH == rVar2) {
                    if (andIncrement < hVar.t()) {
                        pVarO.a();
                    }
                    pVar = pVarO;
                } else {
                    if (objH == j.f35099n) {
                        h hVar2 = this.f35071c;
                        ug.m mVarV = e0.v(hj.l(cVar));
                        try {
                            this.f35070b = mVarV;
                            Object objH2 = hVar2.H(pVarO, i4, andIncrement, this);
                            if (objH2 != rVar) {
                                if (objH2 == rVar2) {
                                    if (andIncrement < hVar2.t()) {
                                        pVarO.a();
                                    }
                                    p pVar2 = (p) h.C.get(hVar2);
                                    while (true) {
                                        if (hVar2.w()) {
                                            ug.m mVar = this.f35070b;
                                            kotlin.jvm.internal.m.c(mVar);
                                            this.f35070b = null;
                                            this.f35069a = j.f35097l;
                                            Throwable thP = hVar.p();
                                            if (thP != null) {
                                                mVar.resumeWith(n5.i(thP));
                                                break;
                                            }
                                            mVar.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = h.f35081c.getAndIncrement(hVar2);
                                        long j11 = j.f35088b;
                                        long j12 = andIncrement2 / j11;
                                        int i10 = (int) (andIncrement2 % j11);
                                        if (pVar2.f37551c != j12) {
                                            p pVarO2 = hVar2.o(j12, pVar2);
                                            if (pVarO2 != null) {
                                                pVar2 = pVarO2;
                                            }
                                        }
                                        Object objH3 = hVar2.H(pVar2, i10, andIncrement2, this);
                                        if (objH3 == j.f35098m) {
                                            a(pVar2, i10);
                                            break;
                                        }
                                        if (objH3 == j.f35100o) {
                                            if (andIncrement2 < hVar2.t()) {
                                                pVar2.a();
                                            }
                                        } else {
                                            if (objH3 == j.f35099n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            pVar2.a();
                                            this.f35069a = objH3;
                                            this.f35070b = null;
                                        }
                                    }
                                } else {
                                    pVarO.a();
                                    this.f35069a = objH2;
                                    this.f35070b = null;
                                }
                                mVarV.c(Boolean.TRUE, null);
                                break;
                            }
                            a(pVarO, i4);
                            Object objR = mVarV.r();
                            bg.a aVar = bg.a.f2840a;
                            return objR;
                        } catch (Throwable th2) {
                            mVarV.z();
                            throw th2;
                        }
                    }
                    pVarO.a();
                    this.f35069a = objH;
                }
            }
            this.f35069a = j.f35097l;
            Throwable thP2 = hVar.p();
            if (thP2 != null) {
                int i11 = zg.s.f37552a;
                throw thP2;
            }
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public final Object c() throws Throwable {
        Object obj = this.f35069a;
        ea.r rVar = j.f35101p;
        if (obj == rVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f35069a = rVar;
        if (obj != j.f35097l) {
            return obj;
        }
        Throwable thR = this.f35071c.r();
        int i4 = zg.s.f37552a;
        throw thR;
    }
}
