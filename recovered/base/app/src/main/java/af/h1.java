package af;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends cg.i implements kg.e {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f592f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(float f10, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, ag.c cVar) {
        super(2, cVar);
        this.f589c = f10;
        this.f590d = t0Var;
        this.f591e = t0Var2;
        this.f592f = t0Var3;
        this.C = t0Var4;
        this.D = t0Var5;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        h1 h1Var = new h1(this.f589c, this.f590d, this.f591e, this.f592f, this.C, this.D, cVar);
        h1Var.f588b = obj;
        return h1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h1) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        n1.a0 a0Var = (n1.a0) this.f588b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f587a;
        vf.r rVar = vf.r.f34459a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        g1 g1Var = new g1(this.f589c, this.f590d, this.f591e, this.f592f, this.C, this.D);
        this.f588b = null;
        this.f587a = 1;
        Object objG = v.i0.g(a0Var, new v.y1(g1Var, null), this);
        if (objG != aVar) {
            objG = rVar;
        }
        return objG == aVar ? aVar : rVar;
    }
}
