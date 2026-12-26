package l0;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f26405c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(kg.c cVar, ag.c cVar2, int i4) {
        super(2, cVar2);
        this.f26403a = i4;
        this.f26405c = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f26403a) {
            case 0:
                return new p1(this.f26405c, cVar, 0);
            default:
                return new p1(this.f26405c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f26403a) {
            case 0:
                break;
        }
        return ((p1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f26403a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f26404b;
                if (i4 == 0) {
                    n5.y(obj);
                    this.f26404b = 1;
                    if (ug.e0.n(16L, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return this.f26405c.invoke(new Long(System.nanoTime()));
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f26404b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f26404b = 1;
                Object objInvoke = this.f26405c.invoke(this);
                return objInvoke == aVar2 ? aVar2 : objInvoke;
        }
    }
}
