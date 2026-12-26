package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f33816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1(u0 u0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33814a = i4;
        this.f33816c = u0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33814a) {
            case 0:
                return new r1(this.f33816c, cVar, 0);
            case 1:
                return new r1(this.f33816c, cVar, 1);
            default:
                return new r1(this.f33816c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33814a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((r1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f33814a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f33815b;
                if (i4 == 0) {
                    n5.y(obj);
                    this.f33815b = 1;
                    if (this.f33816c.a(this) == aVar) {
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
                int i10 = this.f33815b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f33815b = 1;
                    if (this.f33816c.a(this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f33815b;
                if (i11 == 0) {
                    n5.y(obj);
                    this.f33815b = 1;
                    if (this.f33816c.a(this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
