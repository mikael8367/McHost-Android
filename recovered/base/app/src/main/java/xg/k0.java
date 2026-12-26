package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f36120a;

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        k0 k0Var = new k0(2, cVar);
        k0Var.f36120a = ((Number) obj).intValue();
        return k0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k0) create(Integer.valueOf(((Number) obj).intValue()), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return Boolean.valueOf(this.f36120a > 0);
    }
}
