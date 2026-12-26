package androidx.room;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f1711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(ag.c cVar, kg.c cVar2, int i4) {
        super(2, cVar);
        this.f1708a = i4;
        this.f1711d = cVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f1708a) {
            case 0:
                o0 o0Var = new o0(this.f1711d, cVar, 0);
                o0Var.f1710c = obj;
                return o0Var;
            case 1:
                o0 o0Var2 = new o0(cVar, this.f1711d, 1);
                o0Var2.f1710c = obj;
                return o0Var2;
            case 2:
                o0 o0Var3 = new o0(cVar, this.f1711d, 2);
                o0Var3.f1710c = obj;
                return o0Var3;
            default:
                o0 o0Var4 = new o0(this.f1711d, cVar, 3);
                o0Var4.f1710c = obj;
                return o0Var4;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1708a) {
            case 0:
                return ((o0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((o0) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((o0) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((o0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        switch (this.f1708a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f1709b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                if (((ug.c0) this.f1710c).getCoroutineContext().get(y0.f1765b) == null) {
                    throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
                }
                this.f1709b = 1;
                Object objInvoke = this.f1711d.invoke(this);
                return objInvoke == aVar ? aVar : objInvoke;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f1709b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f1709b = 1;
                Object objInvoke2 = this.f1711d.invoke(this);
                return objInvoke2 == aVar2 ? aVar2 : objInvoke2;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f1709b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f1709b = 1;
                Object objInvoke3 = this.f1711d.invoke(this);
                return objInvoke3 == aVar3 ? aVar3 : objInvoke3;
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f1709b;
                try {
                    if (i12 == 0) {
                        n5.y(obj);
                        kg.c cVar = this.f1711d;
                        this.f1710c = null;
                        this.f1709b = 1;
                        if (cVar.invoke(this) == aVar4) {
                            return aVar4;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    objI = vf.r.f34459a;
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return Boolean.valueOf(!(objI instanceof vf.h));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(kg.c cVar, ag.c cVar2, int i4) {
        super(2, cVar2);
        this.f1708a = i4;
        this.f1711d = cVar;
    }
}
