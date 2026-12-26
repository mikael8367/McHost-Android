package gf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f22430a;

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        g2 g2Var = new g2(2, cVar);
        g2Var.f22430a = ((Boolean) obj).booleanValue();
        return g2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((g2) create(bool, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        boolean z2 = this.f22430a;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return Boolean.valueOf(z2);
    }
}
