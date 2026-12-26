package gf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22338c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(l2 l2Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22336a = i4;
        this.f22338c = l2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22336a) {
            case 0:
                return new c1(this.f22338c, cVar, 0);
            case 1:
                return new c1(this.f22338c, cVar, 1);
            case 2:
                return new c1(this.f22338c, cVar, 2);
            case 3:
                return new c1(this.f22338c, cVar, 3);
            case 4:
                return new c1(this.f22338c, cVar, 4);
            case 5:
                return new c1(this.f22338c, cVar, 5);
            case 6:
                return new c1(this.f22338c, cVar, 6);
            case 7:
                return new c1(this.f22338c, cVar, 7);
            case 8:
                return new c1(this.f22338c, cVar, 8);
            case 9:
                return new c1(this.f22338c, cVar, 9);
            case 10:
                return new c1(this.f22338c, cVar, 10);
            default:
                return new c1(this.f22338c, cVar, 11);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22336a) {
            case 0:
                ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 1:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                return ((c1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x014b  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objG;
        Object objI;
        String str;
        Object objI2;
        xg.s0 s0Var;
        switch (this.f22336a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22337b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                l2 l2Var = this.f22338c;
                xg.h1 h1Var = l2Var.f22559b.f34320b.f30517e;
                a1 a1Var = new a1(l2Var, 1);
                this.f22337b = 1;
                h1Var.collect(a1Var, this);
                return aVar;
            case 1:
                l2 l2Var2 = this.f22338c;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22337b;
                if (i10 == 0) {
                    n5.y(obj);
                    xg.g gVarM = xg.k.m(new androidx.room.m(new xg.g[]{l2Var2.f22568e.f34356m, l2Var2.f22559b.f34338u, qf.e.f30597b}, new d1(4, null)));
                    a1 a1Var2 = new a1(l2Var2, 3);
                    this.f22337b = 1;
                    if (gVarM.collect(a1Var2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f22337b;
                if (i11 == 0) {
                    n5.y(obj);
                    l2 l2Var3 = this.f22338c;
                    xg.g gVar = l2Var3.f22559b.f34337t;
                    a1 a1Var3 = new a1(l2Var3, 4);
                    this.f22337b = 1;
                    if (gVar.collect(a1Var3, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f22337b;
                if (i12 == 0) {
                    n5.y(obj);
                    kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
                    b0Var.f26124a = Long.MAX_VALUE;
                    l2 l2Var4 = this.f22338c;
                    xg.g gVar2 = l2Var4.f22559b.f34337t;
                    androidx.room.l lVar = new androidx.room.l(6, l2Var4, b0Var);
                    this.f22337b = 1;
                    if (gVar2.collect(lVar, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f22337b;
                if (i13 == 0) {
                    n5.y(obj);
                    l2 l2Var5 = this.f22338c;
                    xg.g gVar3 = l2Var5.f22559b.f34338u;
                    a1 a1Var4 = new a1(l2Var5, 5);
                    this.f22337b = 1;
                    if (gVar3.collect(a1Var4, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 5:
                vf.r rVar = vf.r.f34459a;
                l2 l2Var6 = this.f22338c;
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f22337b;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                xg.h1 h1Var2 = l2Var6.E;
                xg.h1 h1Var3 = l2Var6.P;
                xg.h1 h1Var4 = l2Var6.C;
                e1 e1Var = new e1(4, null);
                androidx.room.l lVar2 = new androidx.room.l(7, c0Var, l2Var6);
                this.f22337b = 1;
                Object objA = yg.c.a(this, xg.o0.f36158a, new xg.n0((ag.c) null, e1Var), lVar2, new xg.g[]{h1Var2, h1Var3, h1Var4});
                if (objA != bg.a.f2840a) {
                    objA = rVar;
                }
                return objA == aVar6 ? aVar6 : rVar;
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i15 = this.f22337b;
                if (i15 == 0) {
                    n5.y(obj);
                    l2 l2Var7 = this.f22338c;
                    androidx.room.m mVar = l2Var7.f22568e.f34356m;
                    a1 a1Var5 = new a1(l2Var7, 6);
                    this.f22337b = 1;
                    if (mVar.collect(a1Var5, this) == aVar7) {
                        return aVar7;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 7:
                vf.r rVar2 = vf.r.f34459a;
                bg.a aVar8 = bg.a.f2840a;
                int i16 = this.f22337b;
                if (i16 == 0) {
                    n5.y(obj);
                    xg.h1 h1Var5 = this.f22338c.C0;
                    Boolean bool = Boolean.FALSE;
                    h1Var5.getClass();
                    h1Var5.k(null, bool);
                    l2 l2Var8 = this.f22338c;
                    l2Var8.F1 = 0L;
                    l2Var8.E1++;
                    l2Var8.i("[McHost] Google sign-in was cancelled before completion.");
                    l2 l2Var9 = this.f22338c;
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_b269c61a44);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                    }
                    this.f22337b = 1;
                    objG = l2.g(l2Var9, this);
                    if (objG == aVar8) {
                        return aVar8;
                    }
                    break;
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    objG = obj;
                }
                if (((Boolean) objG).booleanValue()) {
                    return rVar2;
                }
                l2 l2Var10 = this.f22338c;
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_7b894dda9b);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str == null) {
                        str = "Google sign-in closed before returning an account. Try again. If this happens immediately in the Google Play tester build, Firebase is missing the release or Play App Signing SHA fingerprints for com.fatfrog.mchost.";
                    }
                    break;
                } else {
                    str = "Google sign-in closed before returning an account. Try again. If this happens immediately in the Google Play tester build, Firebase is missing the release or Play App Signing SHA fingerprints for com.fatfrog.mchost.";
                }
                Set set = l2.Q1;
                l2Var10.g0(str);
                return rVar2;
            case 8:
                bg.a aVar9 = bg.a.f2840a;
                int i17 = this.f22337b;
                if (i17 == 0) {
                    n5.y(obj);
                    l2 l2Var11 = this.f22338c;
                    this.f22337b = 1;
                    Set set2 = l2.Q1;
                    if (l2Var11.U(false, true, this) == aVar9) {
                        return aVar9;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 9:
                bg.a aVar10 = bg.a.f2840a;
                int i18 = this.f22337b;
                if (i18 == 0) {
                    n5.y(obj);
                    l2 l2Var12 = this.f22338c;
                    ServerService serverService = l2Var12.A;
                    if (serverService == null || (s0Var = serverService.D) == null) {
                        return vf.r.f34459a;
                    }
                    a1 a1Var6 = new a1(l2Var12, 7);
                    this.f22337b = 1;
                    if (s0Var.f36175a.collect(a1Var6, this) == aVar10) {
                        return aVar10;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                int i19 = this.f22337b;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                xg.g gVar4 = this.f22338c.f22559b.f34338u;
                g2 g2Var = new g2(2, null);
                this.f22337b = 1;
                Object objP = xg.k.p(gVar4, g2Var, this);
                return objP == aVar11 ? aVar11 : objP;
            default:
                bg.a aVar12 = bg.a.f2840a;
                int i20 = this.f22337b;
                if (i20 == 0) {
                    n5.y(obj);
                    ServerService serverService2 = this.f22338c.A;
                    if (serverService2 != null) {
                        this.f22337b = 1;
                        if (ServerService.G(serverService2, null, null, 0L, null, null, this, 63) == aVar12) {
                            return aVar12;
                        }
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
