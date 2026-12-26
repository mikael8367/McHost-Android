package df;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b3 implements xg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xg.g f19770b;

    public /* synthetic */ b3(xg.g gVar, int i4) {
        this.f19769a = i4;
        this.f19770b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    @Override // xg.g
    public final Object collect(xg.h hVar, ag.c cVar) {
        xg.x xVar;
        yg.a e10;
        Object obj;
        switch (this.f19769a) {
            case 0:
                Object objCollect = this.f19770b.collect(new d6.e(hVar, 1), cVar);
                return objCollect == bg.a.f2840a ? objCollect : vf.r.f34459a;
            case 1:
                Object objCollect2 = this.f19770b.collect(new d6.e(hVar, 2), cVar);
                return objCollect2 == bg.a.f2840a ? objCollect2 : vf.r.f34459a;
            case 2:
                Object objCollect3 = this.f19770b.collect(new d6.e(hVar, 3), cVar);
                return objCollect3 == bg.a.f2840a ? objCollect3 : vf.r.f34459a;
            case 3:
                Object objCollect4 = this.f19770b.collect(new d6.e(hVar, 4), cVar);
                return objCollect4 == bg.a.f2840a ? objCollect4 : vf.r.f34459a;
            case 4:
                Object objCollect5 = this.f19770b.collect(new androidx.room.l(new kotlin.jvm.internal.a0(), hVar, 13), cVar);
                return objCollect5 == bg.a.f2840a ? objCollect5 : vf.r.f34459a;
            case 5:
                if (cVar instanceof xg.x) {
                    xVar = (xg.x) cVar;
                    int i4 = xVar.f36206b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        xVar.f36206b = i4 - Integer.MIN_VALUE;
                    } else {
                        xVar = new xg.x(this, cVar);
                    }
                } else {
                    xVar = new xg.x(this, cVar);
                }
                Object obj2 = xVar.f36205a;
                bg.a aVar = bg.a.f2840a;
                int i10 = xVar.f36206b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = xVar.f36208d;
                    try {
                        n5.y(obj2);
                    } catch (yg.a e11) {
                        e10 = e11;
                        if (e10.f36614a != obj) {
                            throw e10;
                        }
                    }
                    break;
                } else {
                    n5.y(obj2);
                    Object obj3 = new Object();
                    kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
                    try {
                        xg.g gVar = this.f19770b;
                        b5.k kVar = new b5.k(a0Var, hVar, obj3);
                        xVar.f36208d = obj3;
                        xVar.f36206b = 1;
                        if (gVar.collect(kVar, xVar) == aVar) {
                            return aVar;
                        }
                    } catch (yg.a e12) {
                        e10 = e12;
                        obj = obj3;
                        if (e10.f36614a != obj) {
                            throw e10;
                        }
                    }
                }
                return vf.r.f34459a;
            default:
                Object objCollect6 = this.f19770b.collect(new d6.e(hVar, 6), cVar);
                return objCollect6 == bg.a.f2840a ? objCollect6 : vf.r.f34459a;
        }
    }
}
