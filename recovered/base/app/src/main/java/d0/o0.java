package d0;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1.a0 f19152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f19153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(n1.a0 a0Var, h1 h1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19150a = i4;
        this.f19152c = a0Var;
        this.f19153d = h1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19150a) {
            case 0:
                return new o0(this.f19152c, this.f19153d, cVar, 0);
            case 1:
                return new o0(this.f19152c, this.f19153d, cVar, 1);
            default:
                return new o0(this.f19152c, this.f19153d, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19150a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((o0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f19150a;
        h1 h1Var = this.f19153d;
        n1.a0 a0Var = this.f19152c;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f19151b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f19151b = 1;
                    return z0.n(a0Var, h1Var, this) == aVar ? aVar : rVar;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f19151b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                this.f19151b = 1;
                Object objG = v.i0.g(a0Var, new e1(h1Var, null), this);
                if (objG != aVar2) {
                    objG = rVar;
                }
                return objG == aVar2 ? aVar2 : rVar;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i12 = this.f19151b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                this.f19151b = 1;
                c1 c1Var = new c1(h1Var, 0);
                d1 d1Var = new d1(h1Var, 0);
                d1 d1Var2 = new d1(h1Var, 1);
                s sVar = new s(h1Var, 2);
                v.u uVar = v.a0.f33660a;
                Object objG2 = v.i0.g(a0Var, new v.y(c1Var, sVar, d1Var2, d1Var, null), this);
                if (objG2 != aVar3) {
                    objG2 = rVar;
                }
                if (objG2 != aVar3) {
                    objG2 = rVar;
                }
                return objG2 == aVar3 ? aVar3 : rVar;
        }
    }
}
