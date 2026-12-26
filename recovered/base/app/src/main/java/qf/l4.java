package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l4 extends cg.i implements kg.c {
    public final /* synthetic */ String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f30803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f30805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o4 f30806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f30807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l4(kotlin.jvm.internal.c0 c0Var, o4 o4Var, j1 j1Var, String str, ag.c cVar, int i4) {
        super(1, cVar);
        this.f30802a = i4;
        this.f30805d = c0Var;
        this.f30806e = o4Var;
        this.f30807f = j1Var;
        this.C = str;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f30802a) {
            case 0:
                return new l4(this.f30805d, this.f30806e, this.f30807f, this.C, cVar, 0);
            default:
                return new l4(this.f30805d, this.f30806e, this.f30807f, this.C, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f30802a) {
            case 0:
                break;
        }
        return ((l4) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.jvm.internal.c0 c0Var;
        kotlin.jvm.internal.c0 c0Var2;
        switch (this.f30802a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f30804c;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    n5 n5Var = this.f30806e.f30881b;
                    String str = this.f30807f.f30739a;
                    kotlin.jvm.internal.c0 c0Var3 = this.f30805d;
                    this.f30803b = c0Var3;
                    this.f30804c = 1;
                    obj = n5Var.b(str, this.C, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    c0Var = c0Var3;
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0Var = this.f30803b;
                    cf.n5.y(obj);
                }
                c0Var.f26126a = obj;
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f30804c;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    n5 n5Var2 = this.f30806e.f30881b;
                    String str2 = this.f30807f.f30739a;
                    kotlin.jvm.internal.c0 c0Var4 = this.f30805d;
                    this.f30803b = c0Var4;
                    this.f30804c = 1;
                    obj = n5Var2.b(str2, this.C, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                    c0Var2 = c0Var4;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0Var2 = this.f30803b;
                    cf.n5.y(obj);
                }
                c0Var2.f26126a = obj;
                return vf.r.f34459a;
        }
    }
}
