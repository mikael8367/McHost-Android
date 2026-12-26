package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w.k f24447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0.r f24448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(w.k kVar, v0.r rVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f24445a = i4;
        this.f24447c = kVar;
        this.f24448d = rVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f24445a) {
            case 0:
                return new p0(this.f24447c, this.f24448d, cVar, 0);
            case 1:
                return new p0(this.f24447c, this.f24448d, cVar, 1);
            default:
                return new p0(this.f24447c, this.f24448d, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f24445a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((p0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f24445a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f24446b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return vf.r.f34459a;
                }
                cf.n5.y(obj);
                xg.w0 w0Var = this.f24447c.f34482a;
                o0 o0Var = new o0(this.f24448d, 0);
                this.f24446b = 1;
                w0Var.collect(o0Var, this);
                return aVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f24446b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return vf.r.f34459a;
                }
                cf.n5.y(obj);
                xg.w0 w0Var2 = this.f24447c.f34482a;
                o0 o0Var2 = new o0(this.f24448d, 1);
                this.f24446b = 1;
                w0Var2.collect(o0Var2, this);
                return aVar2;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f24446b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return vf.r.f34459a;
                }
                cf.n5.y(obj);
                xg.w0 w0Var3 = this.f24447c.f34482a;
                o0 o0Var3 = new o0(this.f24448d, 2);
                this.f24446b = 1;
                w0Var3.collect(o0Var3, this);
                return aVar3;
        }
    }
}
