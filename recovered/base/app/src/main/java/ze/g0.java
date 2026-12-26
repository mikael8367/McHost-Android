package ze;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f37307c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(u uVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f37305a = i4;
        this.f37307c = uVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f37305a) {
            case 0:
                return new g0(this.f37307c, cVar, 0);
            case 1:
                return new g0(this.f37307c, cVar, 1);
            case 2:
                return new g0(this.f37307c, cVar, 2);
            case 3:
                return new g0(this.f37307c, cVar, 3);
            default:
                return new g0(this.f37307c, cVar, 4);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f37305a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((g0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f37305a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f37306b;
                if (i4 == 0) {
                    n5.y(obj);
                    this.f37306b = 1;
                    if (this.f37307c.p(true, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f37306b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f37306b = 1;
                    if (this.f37307c.p(false, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f37306b;
                if (i11 == 0) {
                    n5.y(obj);
                    this.f37306b = 1;
                    if (this.f37307c.a(this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f37306b;
                if (i12 == 0) {
                    n5.y(obj);
                    this.f37306b = 1;
                    if (this.f37307c.d(this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f37306b;
                if (i13 == 0) {
                    n5.y(obj);
                    this.f37306b = 1;
                    if (this.f37307c.p(true, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
