package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f5 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(l0.t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f26936a = i4;
        this.f26938c = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f26936a) {
            case 0:
                return new f5(this.f26938c, cVar, 0);
            default:
                return new f5(this.f26938c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f26936a) {
            case 0:
                break;
        }
        return ((f5) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f26936a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f26937b;
                l0.t0 t0Var = this.f26938c;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        this.f26937b = 1;
                        if (ug.e0.n(1800L, this) == aVar) {
                            return aVar;
                        }
                    }
                    return vf.r.f34459a;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                t0Var.setValue(Boolean.FALSE);
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f26937b;
                l0.t0 t0Var2 = this.f26938c;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    if (((Boolean) t0Var2.getValue()).booleanValue()) {
                        this.f26937b = 1;
                        if (ug.e0.n(1800L, this) == aVar2) {
                            return aVar2;
                        }
                    }
                    return vf.r.f34459a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                t0Var2.setValue(Boolean.FALSE);
                return vf.r.f34459a;
        }
    }
}
