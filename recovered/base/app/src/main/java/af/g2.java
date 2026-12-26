package af;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t.b f568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t.b f570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(t.b bVar, float f10, t.b bVar2, float f11, ag.c cVar) {
        super(2, cVar);
        this.f568b = bVar;
        this.f569c = f10;
        this.f570d = bVar2;
        this.f571e = f11;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        g2 g2Var = new g2(this.f568b, this.f569c, this.f570d, this.f571e, cVar);
        g2Var.f567a = obj;
        return g2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        g2 g2Var = (g2) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        g2Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ug.c0 c0Var = (ug.c0) this.f567a;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        ug.e0.D(c0Var, null, null, new f2(this.f568b, this.f569c, null, 0), 3);
        ug.e0.D(c0Var, null, null, new f2(this.f570d, this.f571e, null, 1), 3);
        return vf.r.f34459a;
    }
}
