package i0;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import t.b1;
import t.v;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f23554c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(i iVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f23552a = i4;
        this.f23554c = iVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f23552a) {
            case 0:
                return new g(this.f23554c, cVar, 0);
            case 1:
                return new g(this.f23554c, cVar, 1);
            case 2:
                return new g(this.f23554c, cVar, 2);
            default:
                return new g(this.f23554c, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f23552a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((g) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f23552a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f23553b;
                if (i4 == 0) {
                    n5.y(obj);
                    t.b bVar = this.f23554c.f23564g;
                    Float f10 = new Float(1.0f);
                    b1 b1VarP = t.c.p(75, 0, v.f32464d, 2);
                    this.f23553b = 1;
                    if (t.b.c(bVar, f10, b1VarP, this) == aVar) {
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
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f23553b;
                if (i10 == 0) {
                    n5.y(obj);
                    t.b bVar2 = this.f23554c.f23565h;
                    Float f11 = new Float(1.0f);
                    b1 b1VarP2 = t.c.p(225, 0, v.f32461a, 2);
                    this.f23553b = 1;
                    if (t.b.c(bVar2, f11, b1VarP2, this) == aVar2) {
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
                int i11 = this.f23553b;
                if (i11 == 0) {
                    n5.y(obj);
                    t.b bVar3 = this.f23554c.f23566i;
                    Float f12 = new Float(1.0f);
                    b1 b1VarP3 = t.c.p(225, 0, v.f32464d, 2);
                    this.f23553b = 1;
                    if (t.b.c(bVar3, f12, b1VarP3, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f23553b;
                if (i12 == 0) {
                    n5.y(obj);
                    t.b bVar4 = this.f23554c.f23564g;
                    Float f13 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    b1 b1VarP4 = t.c.p(150, 0, v.f32464d, 2);
                    this.f23553b = 1;
                    if (t.b.c(bVar4, f13, b1VarP4, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
