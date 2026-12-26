package v;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f33870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t.h f33871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.z f33872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(float f10, t.h hVar, kotlin.jvm.internal.z zVar, ag.c cVar) {
        super(2, cVar);
        this.f33870c = f10;
        this.f33871d = hVar;
        this.f33872e = zVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        x0 x0Var = new x0(this.f33870c, this.f33871d, this.f33872e, cVar);
        x0Var.f33869b = obj;
        return x0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x0) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33868a;
        if (i4 == 0) {
            n5.y(obj);
            int i10 = 16;
            f0.a0 a0Var = new f0.a0(i10, this.f33872e, (y0) this.f33869b);
            this.f33868a = 1;
            if (t.c.c(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f33870c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f33871d, a0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }
}
