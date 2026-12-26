package yg;

import cf.hj;
import cf.kk;
import kotlin.jvm.internal.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag.c[] f36619a = new ag.c[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ea.r f36620b = new ea.r("NULL", 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ea.r f36621c = new ea.r("UNINITIALIZED", 4);

    public static final Object a(ag.c cVar, kg.a aVar, kg.f fVar, xg.h hVar, xg.g[] gVarArr) {
        kk kkVar = new kk(null, aVar, fVar, hVar, gVarArr);
        o oVar = new o(cVar, cVar.getContext());
        Object objQ = d9.a.q(oVar, true, oVar, kkVar);
        return objQ == bg.a.f2840a ? objQ : vf.r.f34459a;
    }

    public static /* synthetic */ xg.g b(p pVar, ag.h hVar, int i4, wg.a aVar, int i10) {
        if ((i10 & 1) != 0) {
            hVar = ag.i.f965a;
        }
        if ((i10 & 2) != 0) {
            i4 = -3;
        }
        if ((i10 & 4) != 0) {
            aVar = wg.a.f35065a;
        }
        return pVar.a(hVar, i4, aVar);
    }

    public static final Object c(ag.h hVar, Object obj, Object obj2, kg.e eVar, ag.c frame) {
        Object objInvoke;
        Object objN = zg.b.n(hVar, obj2);
        try {
            w wVar = new w(frame, hVar);
            if (eVar == null) {
                objInvoke = hj.w(eVar, obj, wVar);
            } else {
                f0.c(2, eVar);
                objInvoke = eVar.invoke(obj, wVar);
            }
            zg.b.g(hVar, objN);
            if (objInvoke == bg.a.f2840a) {
                kotlin.jvm.internal.m.f(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th2) {
            zg.b.g(hVar, objN);
            throw th2;
        }
    }
}
