package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f33785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f33782a = 2;
        this.f33785d = j;
        this.f33784c = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33782a) {
            case 0:
                o0 o0Var = new o0((o1) this.f33784c, this.f33785d, cVar, 0);
                o0Var.f33783b = obj;
                return o0Var;
            case 1:
                o0 o0Var2 = new o0((o1) this.f33784c, this.f33785d, cVar, 1);
                o0Var2.f33783b = obj;
                return o0Var2;
            default:
                o0 o0Var3 = new o0(this.f33785d, (kg.c) this.f33784c, cVar);
                o0Var3.f33783b = obj;
                return o0Var3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f33782a) {
            case 0:
                o0 o0Var = (o0) create((y0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                o0Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                o0 o0Var2 = (o0) create((y0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                o0Var2.invokeSuspend(rVar2);
                return rVar2;
            default:
                return ((o0) create((xe.b) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f33782a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f33784c;
        long j = this.f33785d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                ((o1) obj2).a((y0) this.f33783b, j, 4);
                return rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                ((o1) obj2).a((y0) this.f33783b, j, 4);
                return rVar;
            default:
                xe.b bVar = (xe.b) this.f33783b;
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                long j10 = bVar.f35940d;
                String str = bVar.f35937a;
                boolean z2 = false;
                if (j10 > j && !sg.k.e0(str, "[USER]", false) && ((Boolean) ((kg.c) obj2).invoke(str)).booleanValue()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(o1 o1Var, long j, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33782a = i4;
        this.f33784c = o1Var;
        this.f33785d = j;
    }
}
