package d0;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t.b f19086c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(t.b bVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19084a = i4;
        this.f19086c = bVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19084a) {
            case 0:
                return new i1(this.f19086c, cVar, 0);
            case 1:
                return new i1(this.f19086c, cVar, 1);
            default:
                return new i1(this.f19086c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19084a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((i1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19084a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19085b;
                t.b bVar = this.f19086c;
                if (i4 != 0) {
                    if (i4 == 1) {
                        n5.y(obj);
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                Float f10 = new Float(1.0f);
                this.f19085b = 1;
                if (bVar.e(this, f10) == aVar) {
                    return aVar;
                }
                Float f11 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                t.a0 a0Var = l1.f19126a;
                this.f19085b = 2;
                if (t.b.c(bVar, f11, a0Var, this) == aVar) {
                    return aVar;
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f19085b;
                if (i10 == 0) {
                    n5.y(obj);
                    i1 i1Var = new i1(this.f19086c, null, 0);
                    this.f19085b = 1;
                    if (ug.e0.P(q0.f19180a, i1Var, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f19085b;
                t.b bVar2 = this.f19086c;
                if (i11 != 0) {
                    if (i11 == 1) {
                        n5.y(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                Float f12 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.f19085b = 1;
                if (bVar2.e(this, f12) == aVar3) {
                    return aVar3;
                }
                Float f13 = new Float(1.0f);
                t.b1 b1VarP = t.c.p(650, 0, null, 6);
                this.f19085b = 2;
                if (t.b.c(bVar2, f13, b1VarP, this) == aVar3) {
                    return aVar3;
                }
                return vf.r.f34459a;
        }
    }
}
