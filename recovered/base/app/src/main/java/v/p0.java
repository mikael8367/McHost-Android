package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o1 f33799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f33800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(o1 o1Var, long j, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33797a = i4;
        this.f33799c = o1Var;
        this.f33800d = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33797a) {
            case 0:
                return new p0(this.f33799c, this.f33800d, cVar, 0);
            default:
                return new p0(this.f33799c, this.f33800d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33797a) {
            case 0:
                break;
        }
        return ((p0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f33797a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f33798b;
                if (i4 == 0) {
                    n5.y(obj);
                    o1 o1Var = this.f33799c;
                    i1 i1Var = o1Var.f33786a;
                    o0 o0Var = new o0(o1Var, this.f33800d, null, 0);
                    this.f33798b = 1;
                    if (i1Var.e(u.x0.f33183b, o0Var, this) == aVar) {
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
                int i10 = this.f33798b;
                if (i10 == 0) {
                    n5.y(obj);
                    o1 o1Var2 = this.f33799c;
                    i1 i1Var2 = o1Var2.f33786a;
                    o0 o0Var2 = new o0(o1Var2, this.f33800d, null, 1);
                    this.f33798b = 1;
                    if (i1Var2.e(u.x0.f33183b, o0Var2, this) == aVar2) {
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
