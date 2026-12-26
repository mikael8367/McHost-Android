package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f36144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cg.i f36145b;

    /* JADX WARN: Multi-variable type inference failed */
    public n(g gVar, kg.f fVar) {
        this.f36144a = gVar;
        this.f36145b = (cg.i) fVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v4, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r9v6, types: [cg.i, kg.f] */
    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) {
        m mVar;
        n nVar;
        n1 n1Var;
        ?? r7;
        yg.s sVar;
        Throwable th2;
        yg.s sVar2;
        ?? r10;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i4 = mVar.f36133b;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                mVar.f36133b = i4 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f36132a;
        bg.a aVar = bg.a.f2840a;
        int i10 = mVar.f36133b;
        if (i10 == 0) {
            n5.y(obj);
            try {
                g gVar = this.f36144a;
                mVar.f36135d = this;
                mVar.f36136e = hVar;
                mVar.f36133b = 1;
                if (gVar.collect(hVar, mVar) != aVar) {
                    nVar = this;
                    sVar = new yg.s(hVar, mVar.getContext());
                    r10 = nVar.f36145b;
                    mVar.f36135d = sVar;
                    mVar.f36136e = null;
                    mVar.f36133b = 3;
                    if (r10.invoke(sVar, null, mVar) != aVar) {
                        sVar2 = sVar;
                        sVar2.releaseIntercepted();
                        return vf.r.f34459a;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                nVar = this;
                n1Var = new n1(th);
                r7 = nVar.f36145b;
                mVar.f36135d = th;
                mVar.f36136e = null;
                mVar.f36133b = 2;
                if (k.e(n1Var, r7, th, mVar) == aVar) {
                    throw th;
                }
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                Throwable th4 = (Throwable) mVar.f36135d;
                n5.y(obj);
                throw th4;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar2 = (yg.s) mVar.f36135d;
            try {
                n5.y(obj);
                sVar2.releaseIntercepted();
                return vf.r.f34459a;
            } catch (Throwable th5) {
                th2 = th5;
                sVar2.releaseIntercepted();
                throw th2;
            }
        }
        hVar = mVar.f36136e;
        nVar = (n) mVar.f36135d;
        try {
            n5.y(obj);
            sVar = new yg.s(hVar, mVar.getContext());
            try {
                r10 = nVar.f36145b;
                mVar.f36135d = sVar;
                mVar.f36136e = null;
                mVar.f36133b = 3;
                if (r10.invoke(sVar, null, mVar) != aVar) {
                    sVar2 = sVar;
                    sVar2.releaseIntercepted();
                    return vf.r.f34459a;
                }
            } catch (Throwable th6) {
                th2 = th6;
                sVar2 = sVar;
                sVar2.releaseIntercepted();
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            n1Var = new n1(th);
            r7 = nVar.f36145b;
            mVar.f36135d = th;
            mVar.f36136e = null;
            mVar.f36133b = 2;
            if (k.e(n1Var, r7, th, mVar) == aVar) {
                throw th;
            }
        }
        return aVar;
    }
}
