package af;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jf.i f521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f525f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(jf.i iVar, double d10, double d11, l0.t0 t0Var, o2 o2Var, ag.c cVar) {
        super(2, cVar);
        this.f521b = iVar;
        this.f522c = d10;
        this.f523d = d11;
        this.f524e = t0Var;
        this.f525f = o2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new e2(this.f521b, this.f522c, this.f523d, this.f524e, this.f525f, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f520a;
        if (i4 == 0) {
            n5.y(obj);
            jf.i iVar = this.f521b;
            if (iVar.f25034a == jf.d.f25020c) {
                l0.t0 t0Var = this.f524e;
                t0Var.setValue(o2.a((o2) t0Var.getValue(), this.f522c, this.f523d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, 12));
            } else {
                t.b1 b1VarP = t.c.p(iVar.a(280), 0, null, 6);
                final o2 o2Var = this.f525f;
                final double d10 = this.f522c;
                final double d11 = this.f523d;
                final l0.t0 t0Var2 = this.f524e;
                kg.e eVar = new kg.e() { // from class: af.d2
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        ((Float) obj3).getClass();
                        l0.t0 t0Var3 = t0Var2;
                        o2 o2Var2 = (o2) t0Var3.getValue();
                        o2 o2Var3 = o2Var;
                        double d12 = o2Var3.f727a;
                        double d13 = fFloatValue;
                        double d14 = d12 + ((d10 - d12) * d13);
                        double d15 = o2Var3.f728b;
                        t0Var3.setValue(o2.a(o2Var2, d14, d15 + ((d11 - d15) * d13), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, 12));
                        return vf.r.f34459a;
                    }
                };
                this.f520a = 1;
                if (t.c.c(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, b1VarP, eVar, this) == aVar) {
                    return aVar;
                }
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
