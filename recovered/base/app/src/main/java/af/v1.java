package af;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f887b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(float f10, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f886a = f10;
        this.f887b = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new v1(this.f886a, this.f887b, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        v1 v1Var = (v1) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        v1Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        l0.t0 t0Var = this.f887b;
        if (((o2) t0Var.getValue()).f729c < this.f886a) {
            t0Var.setValue(o2.a((o2) t0Var.getValue(), 0.0d, 0.0d, this.f886a, false, 11));
        }
        return vf.r.f34459a;
    }
}
