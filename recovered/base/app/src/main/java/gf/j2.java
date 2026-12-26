package gf;

import cf.n5;
import df.l4;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22514b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2(l2 l2Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22513a = i4;
        this.f22514b = l2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22513a) {
            case 0:
                return new j2(this.f22514b, cVar, 0);
            case 1:
                return new j2(this.f22514b, cVar, 1);
            case 2:
                return new j2(this.f22514b, cVar, 2);
            case 3:
                return new j2(this.f22514b, cVar, 3);
            default:
                return new j2(this.f22514b, cVar, 4);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22513a) {
            case 0:
                j2 j2Var = (j2) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                j2Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                j2 j2Var2 = (j2) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                j2Var2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                j2 j2Var3 = (j2) create(c0Var, cVar);
                vf.r rVar3 = vf.r.f34459a;
                j2Var3.invokeSuspend(rVar3);
                return rVar3;
            case 3:
                j2 j2Var4 = (j2) create(c0Var, cVar);
                vf.r rVar4 = vf.r.f34459a;
                j2Var4.invokeSuspend(rVar4);
                return rVar4;
            default:
                j2 j2Var5 = (j2) create(c0Var, cVar);
                vf.r rVar5 = vf.r.f34459a;
                j2Var5.invokeSuspend(rVar5);
                return rVar5;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f22513a;
        int i10 = 2;
        ag.c cVar = null;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f22514b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                l2Var.l0();
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                xg.h1 h1Var = l2Var.I0;
                Set setF = l2Var.f22574g.f();
                h1Var.getClass();
                h1Var.k(null, setF);
                break;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                l4 l4Var = l2Var.f22595o;
                n4.a aVarJ = androidx.lifecycle.t0.j(l2Var);
                l4Var.getClass();
                bh.e eVar = ug.p0.f33590a;
                ug.e0.D(aVarJ, bh.d.f2868b, null, new d6.h(l4Var, cVar, i10), 2);
                break;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                l2Var.W("week_offer_shown");
                l2Var.W("offer_pass_shown");
                break;
            default:
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                l2Var.getClass();
                ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new m1(l2Var, cVar, i10), 3);
                break;
        }
        return rVar;
    }
}
