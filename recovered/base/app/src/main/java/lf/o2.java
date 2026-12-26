package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o2 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ long f27261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f27262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27263c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(l0.t0 t0Var, ag.c cVar) {
        super(3, cVar);
        this.f27263c = t0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        o2 o2Var = new o2(this.f27263c, (ag.c) obj3);
        o2Var.f27261a = jLongValue;
        o2Var.f27262b = jLongValue2;
        vf.r rVar = vf.r.f34459a;
        o2Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j = this.f27261a;
        long j10 = this.f27262b;
        bg.a aVar = bg.a.f2840a;
        cf.n5.y(obj);
        vf.g gVar = new vf.g(new Long(j), new Long(j10));
        u0.m mVar = u2.f27580a;
        this.f27263c.setValue(gVar);
        return vf.r.f34459a;
    }
}
