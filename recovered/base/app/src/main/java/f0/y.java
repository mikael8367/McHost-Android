package f0;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0.h1 f21494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(d0.h1 h1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21491a = i4;
        this.f21494d = h1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21491a) {
            case 0:
                y yVar = new y(this.f21494d, cVar, 0);
                yVar.f21493c = obj;
                return yVar;
            default:
                y yVar2 = new y(this.f21494d, cVar, 1);
                yVar2.f21493c = obj;
                return yVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        n1.a0 a0Var = (n1.a0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21491a) {
            case 0:
                break;
        }
        return ((y) create(a0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21491a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f21492b;
                if (i4 == 0) {
                    n5.y(obj);
                    n1.a0 a0Var = (n1.a0) this.f21493c;
                    this.f21492b = 1;
                    if (d0.z0.n(a0Var, this.f21494d, this) == aVar) {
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
                int i10 = this.f21492b;
                if (i10 == 0) {
                    n5.y(obj);
                    n1.a0 a0Var2 = (n1.a0) this.f21493c;
                    this.f21492b = 1;
                    if (d0.z0.n(a0Var2, this.f21494d, this) == aVar2) {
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
