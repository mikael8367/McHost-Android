package t;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ float f32353a;

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        c0 c0Var = new c0(2, cVar);
        c0Var.f32353a = ((Number) obj).floatValue();
        return c0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create(Float.valueOf(((Number) obj).floatValue()), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return Boolean.valueOf(this.f32353a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
