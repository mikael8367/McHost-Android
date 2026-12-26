package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.f f33831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f33832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1.q f33833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(kg.f fVar, u0 u0Var, n1.q qVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33829a = i4;
        this.f33831c = fVar;
        this.f33832d = u0Var;
        this.f33833e = qVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33829a) {
            case 0:
                return new t1(this.f33831c, this.f33832d, this.f33833e, cVar, 0);
            default:
                return new t1(this.f33831c, this.f33832d, this.f33833e, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33829a) {
            case 0:
                break;
        }
        return ((t1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f33829a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f33830b;
                if (i4 == 0) {
                    n5.y(obj);
                    c1.c cVar = new c1.c(this.f33833e.f28319c);
                    this.f33830b = 1;
                    if (this.f33831c.invoke(this.f33832d, cVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f33830b;
                if (i10 == 0) {
                    n5.y(obj);
                    c1.c cVar2 = new c1.c(this.f33833e.f28319c);
                    this.f33830b = 1;
                    if (this.f33831c.invoke(this.f33832d, cVar2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
