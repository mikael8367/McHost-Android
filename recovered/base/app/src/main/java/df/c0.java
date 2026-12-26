package df;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f19780c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(int i4, ag.c cVar, int i10) {
        super(i4, cVar);
        this.f19778a = i10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19778a) {
            case 0:
                c0 c0Var = new c0(2, cVar, 0);
                c0Var.f19780c = ((Number) obj).longValue();
                return c0Var;
            default:
                c0 c0Var2 = new c0(2, cVar, 1);
                c0Var2.f19780c = ((Number) obj).longValue();
                return c0Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        Number number = (Number) obj;
        switch (this.f19778a) {
            case 0:
                return ((c0) create(Long.valueOf(number.longValue()), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((c0) create(Long.valueOf(number.longValue()), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19778a) {
            case 0:
                long j = this.f19780c;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19779b;
                if (i4 == 0) {
                    n5.y(obj);
                    this.f19780c = j;
                    this.f19779b = 1;
                    if (ug.e0.n(j, this) == aVar) {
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
                long j10 = this.f19780c;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f19779b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f19780c = j10;
                    this.f19779b = 1;
                    if (ug.e0.n(j10, this) == aVar2) {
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
