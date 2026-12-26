package b5;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ug.t f2057c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(ug.t tVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2055a = i4;
        this.f2057c = tVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2055a) {
            case 0:
                return new f0(this.f2057c, cVar, 0);
            default:
                return new f0(this.f2057c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2055a) {
            case 0:
                break;
        }
        return ((f0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f2055a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f2056b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f2056b = 1;
                Object objM = this.f2057c.m(this);
                return objM == aVar ? aVar : objM;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f2056b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f2056b = 1;
                    if (this.f2057c.m(this) == aVar2) {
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
