package yg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends f {
    public g(xg.g gVar, ag.h hVar, int i4, wg.a aVar, int i10) {
        super((i10 & 4) != 0 ? -3 : i4, (i10 & 2) != 0 ? ag.i.f965a : hVar, (i10 & 8) != 0 ? wg.a.f35065a : aVar, gVar);
    }

    @Override // yg.e
    public final e d(ag.h hVar, int i4, wg.a aVar) {
        return new g(i4, hVar, aVar, this.f36625d);
    }

    @Override // yg.e
    public final xg.g f() {
        return this.f36625d;
    }

    @Override // yg.f
    public final Object h(xg.h hVar, ag.c cVar) {
        Object objCollect = this.f36625d.collect(hVar, cVar);
        return objCollect == bg.a.f2840a ? objCollect : vf.r.f34459a;
    }
}
