package u;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f33044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w.m f33045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(r rVar, w.m mVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33042a = i4;
        this.f33044c = rVar;
        this.f33045d = mVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33042a) {
            case 0:
                return new a(this.f33044c, this.f33045d, cVar, 0);
            default:
                return new a(this.f33044c, this.f33045d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33042a) {
            case 0:
                break;
        }
        return ((a) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f33042a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f33043b;
                if (i4 == 0) {
                    n5.y(obj);
                    w.k kVar = this.f33044c.L;
                    this.f33043b = 1;
                    if (kVar.a(this.f33045d, this) == aVar) {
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
                int i10 = this.f33043b;
                if (i10 == 0) {
                    n5.y(obj);
                    w.k kVar2 = this.f33044c.L;
                    w.n nVar = new w.n(this.f33045d);
                    this.f33043b = 1;
                    if (kVar2.a(nVar, this) == aVar2) {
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
