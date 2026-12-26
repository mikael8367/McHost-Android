package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o5 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r5 f24437b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5(r5 r5Var, int i4) {
        super(1);
        this.f24436a = i4;
        this.f24437b = r5Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        boolean z2;
        switch (this.f24436a) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                r5 r5Var = this.f24437b;
                pg.d dVar = r5Var.f24527b;
                float fM = cf.l3.m(fFloatValue, dVar.f29945a, dVar.f29946b);
                l0.w0 w0Var = r5Var.f24528c;
                if (fM == w0Var.h()) {
                    z2 = false;
                } else {
                    if (fM != w0Var.h()) {
                        kg.c cVar = r5Var.f24529d;
                        if (cVar != null) {
                            cVar.invoke(Float.valueOf(fM));
                        } else {
                            r5Var.b(fM);
                        }
                    }
                    r5Var.f24526a.invoke();
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            default:
                long j = ((c1.c) obj).f2940a;
                r5 r5Var2 = this.f24437b;
                r5Var2.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                r5Var2.F.invoke();
                return vf.r.f34459a;
        }
    }
}
