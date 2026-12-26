package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends cg.h implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33840c;

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        u1 u1Var = new u1(2, cVar);
        u1Var.f33840c = obj;
        return u1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u1) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33839b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        n1.z zVar = (n1.z) this.f33840c;
        this.f33839b = 1;
        Object objE = x1.e(zVar, n1.i.f28310b, this);
        return objE == aVar ? aVar : objE;
    }
}
