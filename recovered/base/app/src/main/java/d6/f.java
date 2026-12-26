package d6;

import androidx.room.m;
import cf.n5;
import s1.f0;
import vf.r;
import xg.p;
import yg.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements xg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19419b;

    public /* synthetic */ f(Object obj, int i4) {
        this.f19418a = i4;
        this.f19419b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r7v10, types: [cg.i, kg.e] */
    @Override // xg.g
    public final Object collect(xg.h hVar, ag.c cVar) throws Throwable {
        xg.a aVar;
        Throwable th2;
        s sVar;
        switch (this.f19418a) {
            case 0:
                Object objCollect = ((m) this.f19419b).collect(new e(hVar, 0), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            case 1:
                Object objCollect2 = ((p) this.f19419b).collect(new e(hVar, 5), cVar);
                return objCollect2 == bg.a.f2840a ? objCollect2 : r.f34459a;
            case 2:
                xg.g[] gVarArr = (xg.g[]) this.f19419b;
                Object objA = yg.c.a(cVar, new f0(gVarArr, 20), new j0.r(3, null), hVar, gVarArr);
                return objA == bg.a.f2840a ? objA : r.f34459a;
            default:
                if (cVar instanceof xg.a) {
                    aVar = (xg.a) cVar;
                    int i4 = aVar.f36040d;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        aVar.f36040d = i4 - Integer.MIN_VALUE;
                    } else {
                        aVar = new xg.a(this, cVar);
                    }
                } else {
                    aVar = new xg.a(this, cVar);
                }
                Object obj = aVar.f36038b;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = aVar.f36040d;
                r rVar = r.f34459a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sVar = aVar.f36037a;
                    try {
                        n5.y(obj);
                        sVar.releaseIntercepted();
                        return rVar;
                    } catch (Throwable th3) {
                        th2 = th3;
                        sVar.releaseIntercepted();
                        throw th2;
                    }
                }
                n5.y(obj);
                s sVar2 = new s(hVar, aVar.getContext());
                try {
                    aVar.f36037a = sVar2;
                    aVar.f36040d = 1;
                    Object objInvoke = ((cg.i) this.f19419b).invoke(sVar2, aVar);
                    if (objInvoke != aVar2) {
                        objInvoke = rVar;
                    }
                    if (objInvoke == aVar2) {
                        return aVar2;
                    }
                    sVar = sVar2;
                    sVar.releaseIntercepted();
                    return rVar;
                } catch (Throwable th4) {
                    th2 = th4;
                    sVar = sVar2;
                    sVar.releaseIntercepted();
                    throw th2;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(kg.e eVar) {
        this.f19418a = 3;
        this.f19419b = (cg.i) eVar;
    }
}
