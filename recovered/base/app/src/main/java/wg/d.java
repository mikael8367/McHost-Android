package wg;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ug.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.k implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f35072a = new d(3, h.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        p pVar;
        h hVar = (h) obj;
        ch.f fVar = (ch.f) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = h.f35080b;
        hVar.getClass();
        p pVar2 = (p) h.C.get(hVar);
        while (!hVar.w()) {
            long andIncrement = h.f35081c.getAndIncrement(hVar);
            long j = j.f35088b;
            long j10 = andIncrement / j;
            int i4 = (int) (andIncrement % j);
            if (pVar2.f37551c != j10) {
                p pVarO = hVar.o(j10, pVar2);
                if (pVarO == null) {
                    continue;
                } else {
                    pVar = pVarO;
                }
            } else {
                pVar = pVar2;
            }
            Object objH = hVar.H(pVar, i4, andIncrement, fVar);
            p pVar3 = pVar;
            if (objH == j.f35098m) {
                l2 l2Var = fVar instanceof l2 ? (l2) fVar : null;
                if (l2Var != null) {
                    l2Var.a(pVar3, i4);
                }
            } else if (objH == j.f35100o) {
                if (andIncrement < hVar.t()) {
                    pVar3.a();
                }
                pVar2 = pVar3;
            } else {
                if (objH == j.f35099n) {
                    throw new IllegalStateException("unexpected");
                }
                pVar3.a();
                ((ch.e) fVar).f5488e = objH;
            }
            return vf.r.f34459a;
        }
        ((ch.e) fVar).f5488e = j.f35097l;
        return vf.r.f34459a;
    }
}
