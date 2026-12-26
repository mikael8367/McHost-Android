package ug;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s1 extends kotlin.jvm.internal.k implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s1 f33599a = new s1(3, t1.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        vf.r rVar;
        t1 t1Var = (t1) obj;
        ch.f fVar = (ch.f) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f33601a;
        t1Var.getClass();
        do {
            obj4 = t1.f33601a.get(t1Var);
            boolean z2 = obj4 instanceof e1;
            rVar = vf.r.f34459a;
            if (!z2) {
                ((ch.e) fVar).f5488e = rVar;
                return rVar;
            }
        } while (t1Var.P(obj4) < 0);
        ((ch.e) fVar).f5486c = e0.x(t1Var, true, new p1(t1Var, fVar, 1));
        return rVar;
    }
}
