package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36159a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f36160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ cg.i f36161c;

    /* JADX WARN: Multi-variable type inference failed */
    public p(kg.e eVar, g gVar) {
        this.f36161c = (cg.i) eVar;
        this.f36160b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v11, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r2v14, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r2v2, types: [cg.i, kg.e] */
    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) {
        o oVar;
        Throwable th2;
        yg.s sVar;
        p pVar;
        h hVar2;
        g gVar;
        q qVar;
        p pVar2;
        switch (this.f36159a) {
            case 0:
                if (cVar instanceof o) {
                    oVar = (o) cVar;
                    int i4 = oVar.f36153b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        oVar.f36153b = i4 - Integer.MIN_VALUE;
                    } else {
                        oVar = new o(this, cVar);
                    }
                } else {
                    oVar = new o(this, cVar);
                }
                Object obj = oVar.f36152a;
                bg.a aVar = bg.a.f2840a;
                int i10 = oVar.f36153b;
                if (i10 == 0) {
                    n5.y(obj);
                    yg.s sVar2 = new yg.s(hVar, oVar.getContext());
                    try {
                        ?? r7 = this.f36161c;
                        oVar.f36155d = this;
                        oVar.f36156e = hVar;
                        oVar.f36157f = sVar2;
                        oVar.f36153b = 1;
                        if (r7.invoke(sVar2, oVar) == aVar) {
                            return aVar;
                        }
                        pVar = this;
                        hVar2 = hVar;
                        sVar = sVar2;
                        sVar.releaseIntercepted();
                        gVar = pVar.f36160b;
                        oVar.f36155d = null;
                        oVar.f36156e = null;
                        oVar.f36157f = null;
                        oVar.f36153b = 2;
                        if (gVar.collect(hVar2, oVar) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        sVar = sVar2;
                        sVar.releaseIntercepted();
                        throw th2;
                    }
                } else if (i10 == 1) {
                    sVar = oVar.f36157f;
                    hVar2 = oVar.f36156e;
                    pVar = oVar.f36155d;
                    try {
                        n5.y(obj);
                        sVar.releaseIntercepted();
                        gVar = pVar.f36160b;
                        oVar.f36155d = null;
                        oVar.f36156e = null;
                        oVar.f36157f = null;
                        oVar.f36153b = 2;
                        if (gVar.collect(hVar2, oVar) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        sVar.releaseIntercepted();
                        throw th2;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                if (cVar instanceof q) {
                    qVar = (q) cVar;
                    int i11 = qVar.f36163b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        qVar.f36163b = i11 - Integer.MIN_VALUE;
                    } else {
                        qVar = new q(this, cVar);
                    }
                } else {
                    qVar = new q(this, cVar);
                }
                Object objI = qVar.f36162a;
                Object obj2 = bg.a.f2840a;
                int i12 = qVar.f36163b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        hVar = qVar.f36166e;
                        pVar2 = qVar.f36165d;
                        n5.y(objI);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(objI);
                    }
                    return vf.r.f34459a;
                }
                n5.y(objI);
                qVar.f36165d = this;
                qVar.f36166e = hVar;
                qVar.f36163b = 1;
                objI = k.i(this.f36160b, hVar, qVar);
                if (objI == obj2) {
                    return obj2;
                }
                pVar2 = this;
                Throwable th5 = (Throwable) objI;
                if (th5 != null) {
                    ?? r10 = pVar2.f36161c;
                    qVar.f36165d = null;
                    qVar.f36166e = null;
                    qVar.f36163b = 2;
                    if (r10.invoke(hVar, th5, qVar) == obj2) {
                        return obj2;
                    }
                }
                return vf.r.f34459a;
            default:
                Object objCollect = this.f36160b.collect(new b5.k(new kotlin.jvm.internal.x(), hVar, (kg.e) this.f36161c), cVar);
                return objCollect == bg.a.f2840a ? objCollect : vf.r.f34459a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(g gVar, kg.e eVar) {
        this.f36160b = gVar;
        this.f36161c = (cg.i) eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(g gVar, kg.f fVar) {
        this.f36160b = gVar;
        this.f36161c = (cg.i) fVar;
    }
}
