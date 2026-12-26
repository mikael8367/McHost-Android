package gf;

import cf.n5;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f22322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f22323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(l2 l2Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22320a = i4;
        this.f22323d = l2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22320a) {
            case 0:
                b1 b1Var = new b1(this.f22323d, cVar, 0);
                b1Var.f22322c = obj;
                return b1Var;
            case 1:
                b1 b1Var2 = new b1(this.f22323d, cVar, 1);
                b1Var2.f22322c = obj;
                return b1Var2;
            case 2:
                b1 b1Var3 = new b1(this.f22323d, cVar, 2);
                b1Var3.f22322c = obj;
                return b1Var3;
            case 3:
                b1 b1Var4 = new b1(this.f22323d, cVar, 3);
                b1Var4.f22322c = obj;
                return b1Var4;
            default:
                b1 b1Var5 = new b1(this.f22323d, cVar, 4);
                b1Var5.f22322c = obj;
                return b1Var5;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22320a) {
            case 0:
                ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 1:
                ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 2:
                return ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                return ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objI;
        int i4 = this.f22320a;
        int i10 = 0;
        Object obj2 = vf.r.f34459a;
        l2 l2Var = this.f22323d;
        ag.c cVar = null;
        switch (i4) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f22322c;
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f22321b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                xg.w0 w0Var = l2Var.f22576h.f30924x;
                a1 a1Var = new a1(l2Var, c0Var);
                this.f22322c = null;
                this.f22321b = 1;
                w0Var.collect(a1Var, this);
                return aVar;
            case 1:
                ug.c0 c0Var2 = (ug.c0) this.f22322c;
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f22321b;
                if (i12 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var = l2Var.f22576h.f30923w;
                    a1 a1Var2 = new a1(c0Var2, l2Var);
                    this.f22322c = null;
                    this.f22321b = 1;
                    if (s0Var.f36175a.collect(a1Var2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i13 = this.f22321b;
                try {
                    if (i13 == 0) {
                        n5.y(obj);
                        ve.d0 d0Var = l2Var.f22559b;
                        this.f22322c = null;
                        this.f22321b = 1;
                        if (d0Var.r(this) == aVar3) {
                            obj2 = aVar3;
                        }
                    } else {
                        if (i13 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return obj2;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i14 = this.f22321b;
                try {
                    if (i14 == 0) {
                        n5.y(obj);
                        ve.d0 d0Var2 = l2Var.f22559b;
                        this.f22322c = null;
                        this.f22321b = 1;
                        if (d0Var2.r(this) == aVar4) {
                            obj2 = aVar4;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                return obj2;
            default:
                qf.i0 i0Var = l2Var.f22571f;
                bg.a aVar5 = bg.a.f2840a;
                int i15 = this.f22321b;
                try {
                    if (i15 == 0) {
                        n5.y(obj);
                        this.f22322c = null;
                        this.f22321b = 1;
                        i0Var.f30702b.d();
                        Object objQ = ug.e0.Q(5000L, new qf.e0(i0Var, cVar, i10), this);
                        if (objQ != aVar5) {
                            objQ = obj2;
                        }
                        if (objQ == aVar5) {
                            return aVar5;
                        }
                    } else {
                        if (i15 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    objI = obj2;
                    break;
                } catch (Throwable th4) {
                    objI = n5.i(th4);
                }
                Throwable thB = vf.i.b(objI);
                if (thB != null) {
                    String message = thB.getMessage();
                    if (message == null) {
                        message = thB.getClass().getSimpleName();
                    }
                    String strConcat = "[McHost] Could not clear cached Google sign-in: ".concat(message);
                    Set set = l2.Q1;
                    l2Var.i(strConcat);
                }
                ue.s sVar = l2Var.D1;
                if (sVar != null) {
                    l2Var.i("[McHost] Opening Google sign-in.");
                    sVar.invoke(i0Var.b());
                    return obj2;
                }
                xg.h1 h1Var = l2Var.C0;
                Boolean bool = Boolean.FALSE;
                h1Var.getClass();
                h1Var.k(null, bool);
                l2Var.F1 = 0L;
                xg.h1 h1Var2 = l2Var.f22619w0;
                Boolean bool2 = Boolean.TRUE;
                h1Var2.getClass();
                h1Var2.k(null, bool2);
                l2Var.i("[McHost] Google sign-in launcher is not ready.");
                return obj2;
        }
    }
}
