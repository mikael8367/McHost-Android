package l0;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f26408a = new q1();

    @Override // l0.p0
    public final Object X(kg.c cVar, cg.c cVar2) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(zg.n.f37547a, new p1(cVar, null, 0), cVar2);
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        return sj.q(this, hVar);
    }
}
