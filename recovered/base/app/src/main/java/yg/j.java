package yg;

import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cg.i f36636e;

    /* JADX WARN: Multi-variable type inference failed */
    public j(kg.f fVar, xg.g gVar, ag.h hVar, int i4, wg.a aVar) {
        super(i4, hVar, aVar, gVar);
        this.f36636e = (cg.i) fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cg.i, kg.f] */
    @Override // yg.e
    public final e d(ag.h hVar, int i4, wg.a aVar) {
        return new j(this.f36636e, this.f36625d, hVar, i4, aVar);
    }

    @Override // yg.f
    public final Object h(xg.h hVar, ag.c cVar) {
        Object objM = e0.m(new h(this, hVar, null), cVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }
}
