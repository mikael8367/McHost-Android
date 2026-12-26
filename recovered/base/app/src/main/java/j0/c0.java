package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x.h1 f23978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b7 f23979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f23980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f23981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0.a f23983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(x.h1 h1Var, b7 b7Var, t0.a aVar, a2.b0 b0Var, boolean z2, t0.a aVar2, t0.a aVar3) {
        super(2);
        this.f23978a = h1Var;
        this.f23979b = b7Var;
        this.f23980c = aVar;
        this.f23981d = b0Var;
        this.f23982e = z2;
        this.f23983f = aVar2;
        this.C = aVar3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            float fW = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT + ((m2.b) oVar.l(t1.c1.f32534e)).W(k0.a0.f25170a);
            x0.o oVarE = androidx.room.p0.e(x.l1.a(x0.l.f35300a, this.f23978a));
            b7 b7Var = this.f23979b;
            long j = b7Var.f23969c;
            long j10 = b7Var.f23970d;
            long j11 = b7Var.f23971e;
            x.c cVar = x.i.f35178e;
            i0.d(oVarE, fW, j, j10, j11, this.f23980c, this.f23981d, cVar, this.f23982e ? cVar : x.i.f35174a, this.f23983f, this.C, oVar, 113246208, 3126);
        }
        return vf.r.f34459a;
    }
}
