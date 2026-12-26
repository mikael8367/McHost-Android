package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n5 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r5 f24415a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(r5 r5Var, ag.c cVar) {
        super(3, cVar);
        this.f24415a = r5Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
        ((Number) obj2).floatValue();
        n5 n5Var = new n5(this.f24415a, (ag.c) obj3);
        vf.r rVar = vf.r.f34459a;
        n5Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        bg.a aVar = bg.a.f2840a;
        cf.n5.y(obj);
        this.f24415a.F.invoke();
        return vf.r.f34459a;
    }
}
