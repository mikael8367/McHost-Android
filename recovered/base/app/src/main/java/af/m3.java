package af;

import cf.n5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f690c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m3(Object obj, ag.c cVar, int i4) {
        super(1, cVar);
        this.f688a = i4;
        this.f690c = obj;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f688a) {
            case 0:
                return new m3((kg.c) this.f690c, cVar, 0);
            case 1:
                return new m3((bf.l0) this.f690c, cVar, 1);
            case 2:
                return new m3((gf.l2) this.f690c, cVar, 2);
            case 3:
                return new m3((w3.e) this.f690c, cVar, 3);
            default:
                return new m3((l3) this.f690c, cVar, 4);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f688a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((m3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        switch (this.f688a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f689b;
                if (i4 == 0) {
                    n5.y(obj);
                    kg.c cVar = (kg.c) this.f690c;
                    this.f689b = 1;
                    if (cVar.invoke(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bf.l0 l0Var = (bf.l0) this.f690c;
                xg.h1 h1Var = l0Var.f2537e;
                bf.c2 c2Var = l0Var.f2533a;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f689b;
                vf.r rVar = vf.r.f34459a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        n5.y(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    xg.h1 h1Var2 = l0Var.f2542k;
                    Boolean bool = Boolean.TRUE;
                    h1Var2.getClass();
                    h1Var2.k(null, bool);
                    return rVar;
                }
                n5.y(obj);
                bf.h2 h2Var = (bf.h2) h1Var.getValue();
                if (h2Var != null) {
                    bf.q0 q0Var = c2Var.f2367b;
                    JSONObject jSONObjectPut = new JSONObject().put("invite", h2Var.f2476d);
                    kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                    this.f689b = 1;
                    if (q0Var.a("accept", jSONObjectPut, this) == aVar2) {
                        return aVar2;
                    }
                }
                return rVar;
                h1Var.j(null);
                c2Var.f2367b.getClass();
                String strD = bf.q0.d();
                if (strD != null) {
                    c2Var.q(strD, true);
                }
                c2Var.p(true);
                this.f689b = 2;
                if (l0Var.b(this) == aVar2) {
                    return aVar2;
                }
                xg.h1 h1Var3 = l0Var.f2542k;
                Boolean bool2 = Boolean.TRUE;
                h1Var3.getClass();
                h1Var3.k(null, bool2);
                return rVar;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f689b;
                if (i11 == 0) {
                    n5.y(obj);
                    ve.d0 d0Var = ((gf.l2) this.f690c).f22559b;
                    this.f689b = 1;
                    if (d0Var.r(this) == aVar3) {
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
                int i12 = this.f689b;
                if (i12 == 0) {
                    n5.y(obj);
                    w3.e eVar = (w3.e) this.f690c;
                    this.f689b = 1;
                    if (eVar.cleanUp(this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f689b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                l3 l3Var = (l3) this.f690c;
                this.f689b = 1;
                Object objInvoke = l3Var.invoke(this);
                return objInvoke == aVar5 ? aVar5 : objInvoke;
        }
    }
}
