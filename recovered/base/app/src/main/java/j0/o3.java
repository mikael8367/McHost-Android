package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o3 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ float f24431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f24432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(kg.c cVar, ag.c cVar2) {
        super(3, cVar2);
        this.f24432b = cVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        o3 o3Var = new o3(this.f24432b, (ag.c) obj3);
        o3Var.f24431a = fFloatValue;
        vf.r rVar = vf.r.f34459a;
        o3Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        cf.n5.y(obj);
        this.f24432b.invoke(new Float(this.f24431a));
        return vf.r.f34459a;
    }
}
