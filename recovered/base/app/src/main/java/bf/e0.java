package bf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2417a = i4;
        this.f2418b = t0Var;
        this.f2419c = t0Var2;
        this.f2420d = t0Var3;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2417a) {
            case 0:
                return new e0(this.f2418b, this.f2419c, this.f2420d, cVar, 0);
            default:
                return new e0(this.f2418b, this.f2419c, this.f2420d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2417a) {
            case 0:
                e0 e0Var = (e0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                e0Var.invokeSuspend(rVar);
                return rVar;
            default:
                e0 e0Var2 = (e0) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                e0Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f2417a;
        vf.r rVar = vf.r.f34459a;
        l0.t0 t0Var = this.f2420d;
        l0.t0 t0Var2 = this.f2419c;
        l0.t0 t0Var3 = this.f2418b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                String str = (String) t0Var3.getValue();
                if (str != null) {
                    t0Var2.setValue(str);
                    t0Var.setValue(Boolean.TRUE);
                    e2.f2422a.j(null);
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                u0.m mVar = lf.u2.f27580a;
                if (!kotlin.jvm.internal.m.a((String) t0Var3.getValue(), (String) t0Var2.getValue())) {
                    t0Var.setValue(wf.t.f35060a);
                    t0Var3.setValue((String) t0Var2.getValue());
                }
                break;
        }
        return rVar;
    }
}
