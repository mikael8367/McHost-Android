package w3;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34615a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34617c;

    public /* synthetic */ o(int i4, ag.c cVar) {
        super(i4, cVar);
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f34615a) {
            case 0:
                return new o((x) this.f34617c, (ag.c) obj3).invokeSuspend(vf.r.f34459a);
            default:
                ((Boolean) obj2).getClass();
                o oVar = new o(3, (ag.c) obj3);
                oVar.f34617c = (z) obj;
                return oVar.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f34615a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f34616b;
                if (i4 == 0) {
                    n5.y(obj);
                    x xVar = (x) this.f34617c;
                    this.f34616b = 1;
                    if (x.b(xVar, this) == aVar) {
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
                int i10 = this.f34616b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                z zVar = (z) this.f34617c;
                this.f34616b = 1;
                zVar.getClass();
                Object objA = z.a(zVar, this);
                return objA == aVar2 ? aVar2 : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x xVar, ag.c cVar) {
        super(3, cVar);
        this.f34617c = xVar;
    }
}
