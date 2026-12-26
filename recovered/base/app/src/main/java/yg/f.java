package yg;

import qf.q0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.g f36625d;

    public f(int i4, ag.h hVar, wg.a aVar, xg.g gVar) {
        super(hVar, i4, aVar);
        this.f36625d = gVar;
    }

    @Override // yg.e
    public final Object c(wg.u uVar, ag.c cVar) {
        Object objH = h(new v(uVar), cVar);
        return objH == bg.a.f2840a ? objH : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[RETURN] */
    @Override // yg.e, xg.g
    public final Object collect(xg.h hVar, ag.c cVar) {
        Object objCollect;
        if (this.f36623b == -3) {
            ag.h context = cVar.getContext();
            Boolean bool = Boolean.FALSE;
            p3.b bVar = new p3.b(4);
            ag.h hVar2 = this.f36622a;
            ag.h hVarPlus = !((Boolean) hVar2.fold(bool, bVar)).booleanValue() ? context.plus(hVar2) : e0.q(context, hVar2, false);
            if (kotlin.jvm.internal.m.a(hVarPlus, context)) {
                Object objH = h(hVar, cVar);
                if (objH == bg.a.f2840a) {
                    return objH;
                }
            } else {
                ag.d dVar = ag.d.f964a;
                if (kotlin.jvm.internal.m.a(hVarPlus.get(dVar), context.get(dVar))) {
                    ag.h context2 = cVar.getContext();
                    if (!(hVar instanceof v) && !(hVar instanceof r)) {
                        hVar = new b5.k(hVar, context2);
                    }
                    Object objC = c.c(hVarPlus, hVar, zg.b.m(hVarPlus), new q0(this, (ag.c) null, 24), cVar);
                    if (objC == bg.a.f2840a) {
                        return objC;
                    }
                } else {
                    objCollect = super.collect(hVar, cVar);
                    if (objCollect == bg.a.f2840a) {
                        return objCollect;
                    }
                }
            }
        } else {
            objCollect = super.collect(hVar, cVar);
            if (objCollect == bg.a.f2840a) {
                return objCollect;
            }
        }
        return vf.r.f34459a;
    }

    public abstract Object h(xg.h hVar, ag.c cVar);

    @Override // yg.e
    public final String toString() {
        return this.f36625d + " -> " + super.toString();
    }
}
