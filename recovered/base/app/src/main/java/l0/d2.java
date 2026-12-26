package l0;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f26255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f26256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d2(kg.e eVar, t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f26252a = i4;
        this.f26255d = eVar;
        this.f26256e = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f26252a) {
            case 0:
                d2 d2Var = new d2(this.f26255d, this.f26256e, cVar, 0);
                d2Var.f26254c = obj;
                return d2Var;
            default:
                d2 d2Var2 = new d2(this.f26255d, this.f26256e, cVar, 1);
                d2Var2.f26254c = obj;
                return d2Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f26252a) {
            case 0:
                break;
        }
        return ((d2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f26252a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f26253b;
                if (i4 == 0) {
                    n5.y(obj);
                    f1 f1Var = new f1(this.f26256e, ((ug.c0) this.f26254c).getCoroutineContext());
                    this.f26253b = 1;
                    if (this.f26255d.invoke(f1Var, this) == aVar) {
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
                int i10 = this.f26253b;
                if (i10 == 0) {
                    n5.y(obj);
                    f1 f1Var2 = new f1(this.f26256e, ((ug.c0) this.f26254c).getCoroutineContext());
                    this.f26253b = 1;
                    if (this.f26255d.invoke(f1Var2, this) == aVar2) {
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
