package j0;

import cf.nj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r5 implements v.l0 {
    public boolean C;
    public final l0.w0 G;
    public final l0.w0 H;
    public final s I;
    public final u.z0 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.o f24526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pg.d f24527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.w0 f24528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.c f24529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f24530e = new float[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0.x0 f24531f = l0.p.K(0);
    public final l0.w0 D = l0.p.J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    public final l0.a1 E = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
    public final a2.a F = new a2.a(this, 18);

    public r5(float f10, d0.o oVar, pg.d dVar) {
        this.f24526a = oVar;
        this.f24527b = dVar;
        this.f24528c = l0.p.J(f10);
        float f11 = dVar.f29945a;
        float f12 = dVar.f29946b - f11;
        this.G = l0.p.J(nj.p(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, cf.l3.m(f12 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (f10 - f11) / f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f)));
        this.H = l0.p.J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.I = new s(this, 1);
        this.J = new u.z0();
    }

    public final void a(float f10) {
        float fH = this.f24531f.h();
        l0.w0 w0Var = this.D;
        float f11 = 2;
        float fMax = Math.max(fH - (w0Var.h() / f11), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float fMin = Math.min(w0Var.h() / f11, fMax);
        l0.w0 w0Var2 = this.G;
        float fH2 = w0Var2.h() + f10;
        l0.w0 w0Var3 = this.H;
        w0Var2.i(w0Var3.h() + fH2);
        w0Var3.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float fD = q5.d(w0Var2.h(), fMin, fMax, this.f24530e);
        pg.d dVar = this.f24527b;
        float f12 = fMax - fMin;
        float fP = nj.p(dVar.f29945a, dVar.f29946b, cf.l3.m(f12 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (fD - fMin) / f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f));
        if (fP == this.f24528c.h()) {
            return;
        }
        kg.c cVar = this.f24529d;
        if (cVar != null) {
            cVar.invoke(Float.valueOf(fP));
        } else {
            b(fP);
        }
    }

    public final void b(float f10) {
        pg.d dVar = this.f24527b;
        float f11 = dVar.f29945a;
        float f12 = dVar.f29946b;
        this.f24528c.i(q5.d(cf.l3.m(f10, f11, f12), f11, f12, this.f24530e));
    }

    @Override // v.l0
    public final Object d(v.c cVar, v.g gVar) {
        Object objM = ug.e0.m(new e5.a(this, cVar, (ag.c) null, 21), gVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }
}
