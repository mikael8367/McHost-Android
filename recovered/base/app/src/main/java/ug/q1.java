package ug;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q1 extends kotlin.jvm.internal.k implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f33595a = new q1(3, t1.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object objN;
        t1 t1Var = (t1) obj;
        ch.f fVar = (ch.f) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f33601a;
        t1Var.getClass();
        do {
            objN = t1.f33601a.get(t1Var);
            if (!(objN instanceof e1)) {
                if (!(objN instanceof w)) {
                    objN = e0.N(objN);
                }
                ((ch.e) fVar).f5488e = objN;
            }
            return vf.r.f34459a;
        } while (t1Var.P(objN) < 0);
        ((ch.e) fVar).f5486c = e0.x(t1Var, true, new p1(t1Var, fVar, 0));
        return vf.r.f34459a;
    }
}
