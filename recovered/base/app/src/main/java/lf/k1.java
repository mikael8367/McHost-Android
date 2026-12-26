package lf;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y.v f27109c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(y.v vVar, int i4, ag.c cVar) {
        super(2, cVar);
        this.f27107a = 2;
        this.f27109c = vVar;
        this.f27108b = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27107a) {
            case 0:
                return new k1(this.f27109c, cVar, 0);
            case 1:
                return new k1(this.f27109c, cVar, 1);
            case 2:
                return new k1(this.f27109c, this.f27108b, cVar);
            case 3:
                return new k1(this.f27109c, cVar, 3);
            default:
                return new k1(this.f27109c, cVar, 4);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27107a) {
            case 0:
                return ((k1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((k1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                k1 k1Var = (k1) create((v.y0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                k1Var.invokeSuspend(rVar);
                return rVar;
            case 3:
                return ((k1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((k1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f27107a;
        vf.r rVar = vf.r.f34459a;
        y.v vVar = this.f27109c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f27108b;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    this.f27108b = 1;
                    return y.v.l(vVar, 0, this) == aVar ? aVar : rVar;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                return rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f27108b;
                if (i11 == 0) {
                    cf.n5.y(obj);
                    this.f27108b = 1;
                    return y.v.l(vVar, 0, this) == aVar2 ? aVar2 : rVar;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                return rVar;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                int i12 = this.f27108b;
                com.google.android.gms.common.api.internal.j jVar = vVar.f36355c;
                jVar.g(i12, 0);
                jVar.f6010d = null;
                nb.c cVar = vVar.f36368q;
                ((LinkedHashMap) cVar.f28444a).clear();
                cVar.f28445b = z.e.f36816b;
                androidx.compose.ui.node.a aVar4 = vVar.f36365n;
                if (aVar4 != null) {
                    aVar4.j();
                }
                return rVar;
            case 3:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f27108b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return rVar;
                }
                cf.n5.y(obj);
                t.i iVar = vVar.f36377z;
                Float f10 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                t.k0 k0VarO = t.c.o(1, new Float(0.5f));
                this.f27108b = 1;
                return t.c.f(iVar, f10, k0VarO, true, null, this, 8) == aVar5 ? aVar5 : rVar;
            default:
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f27108b;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return rVar;
                }
                cf.n5.y(obj);
                t.i iVar2 = vVar.f36377z;
                Float f11 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                t.k0 k0VarO2 = t.c.o(1, new Float(0.5f));
                this.f27108b = 1;
                return t.c.f(iVar2, f11, k0VarO2, true, null, this, 8) == aVar6 ? aVar6 : rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(y.v vVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f27107a = i4;
        this.f27109c = vVar;
    }
}
