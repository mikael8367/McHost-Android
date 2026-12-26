package j0;

import com.google.android.gms.internal.ads.b70;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends cg.i implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ q f24267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ y2 f24268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b70 f24270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f24271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b70 b70Var, float f10, ag.c cVar) {
        super(4, cVar);
        this.f24270e = b70Var;
        this.f24271f = f10;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        k kVar = new k(this.f24270e, this.f24271f, (ag.c) obj4);
        kVar.f24267b = (q) obj;
        kVar.f24268c = (y2) obj2;
        kVar.f24269d = obj3;
        return kVar.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f24266a;
        if (i4 == 0) {
            cf.n5.y(obj);
            q qVar = this.f24267b;
            float fD = this.f24268c.d(this.f24269d);
            if (!Float.isNaN(fD)) {
                kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
                b70 b70Var = this.f24270e;
                float fH = Float.isNaN(((l0.w0) b70Var.f6494h).h()) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : ((l0.w0) b70Var.f6494h).h();
                zVar.f26134a = fH;
                t.k0 k0Var = j.f24244a;
                f0.a0 a0Var = new f0.a0(2, qVar, zVar);
                this.f24267b = null;
                this.f24268c = null;
                this.f24266a = 1;
                if (t.c.c(fH, fD, this.f24271f, k0Var, a0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(obj);
        }
        return vf.r.f34459a;
    }
}
