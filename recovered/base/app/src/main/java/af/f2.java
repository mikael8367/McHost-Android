package af;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t.b f546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f547d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2(t.b bVar, float f10, ag.c cVar, int i4) {
        super(2, cVar);
        this.f544a = i4;
        this.f546c = bVar;
        this.f547d = f10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f544a) {
            case 0:
                return new f2(this.f546c, this.f547d, cVar, 0);
            default:
                return new f2(this.f546c, this.f547d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f544a) {
            case 0:
                break;
        }
        return ((f2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f544a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f545b;
                if (i4 == 0) {
                    n5.y(obj);
                    Float f10 = new Float(this.f547d);
                    t.b1 b1VarP = t.c.p(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, t.v.f32464d, 2);
                    this.f545b = 1;
                    if (t.b.c(this.f546c, f10, b1VarP, this) == aVar) {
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
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f545b;
                if (i10 == 0) {
                    n5.y(obj);
                    Float f11 = new Float(this.f547d);
                    t.b1 b1VarP2 = t.c.p(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, t.v.f32464d, 2);
                    this.f545b = 1;
                    if (t.b.c(this.f546c, f11, b1VarP2, this) == aVar2) {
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
