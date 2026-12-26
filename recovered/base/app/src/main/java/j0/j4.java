package j0;

import cf.nj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ q1.q0 C;
    public final /* synthetic */ q1.q0 D;
    public final /* synthetic */ q1.q0 E;
    public final /* synthetic */ q1.q0 F;
    public final /* synthetic */ q1.q0 G;
    public final /* synthetic */ k4 H;
    public final /* synthetic */ q1.j0 I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24258f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(int i4, int i10, q1.q0 q0Var, q1.q0 q0Var2, q1.q0 q0Var3, q1.q0 q0Var4, q1.q0 q0Var5, q1.q0 q0Var6, q1.q0 q0Var7, q1.q0 q0Var8, q1.q0 q0Var9, k4 k4Var, q1.j0 j0Var) {
        super(1);
        this.f24253a = i4;
        this.f24254b = i10;
        this.f24255c = q0Var;
        this.f24256d = q0Var2;
        this.f24257e = q0Var3;
        this.f24258f = q0Var4;
        this.C = q0Var5;
        this.D = q0Var6;
        this.E = q0Var7;
        this.F = q0Var8;
        this.G = q0Var9;
        this.H = k4Var;
        this.I = j0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        float f10;
        int iC;
        q1.p0 p0Var = (q1.p0) obj;
        k4 k4Var = this.H;
        float f11 = k4Var.f24286c;
        boolean z2 = k4Var.f24285b;
        q1.j0 j0Var = this.I;
        float fB = j0Var.b();
        m2.l layoutDirection = j0Var.getLayoutDirection();
        x.t0 t0Var = k4Var.f24287d;
        float f12 = i4.f24233a;
        q1.p0.f(p0Var, this.F, m2.i.f28110b);
        float f13 = u6.f24628b;
        q1.q0 q0Var = this.G;
        int i4 = this.f24253a - (q0Var != null ? q0Var.f30209b : 0);
        int iQ = af.x2.q(t0Var.d() * fB);
        int iQ2 = af.x2.q(androidx.compose.foundation.layout.a.e(t0Var, layoutDirection) * fB);
        float f14 = u6.f24629c * fB;
        q1.q0 q0Var2 = this.f24255c;
        float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (q0Var2 != null) {
            q1.p0.g(p0Var, q0Var2, 0, s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - q0Var2.f30209b) / 2.0f));
        }
        int i10 = this.f24254b;
        q1.q0 q0Var3 = this.f24256d;
        if (q0Var3 != null) {
            f10 = 2.0f;
            q1.p0.g(p0Var, q0Var3, i10 - q0Var3.f30208a, s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - q0Var3.f30209b) / 2.0f));
        } else {
            f10 = 2.0f;
        }
        q1.q0 q0Var4 = this.D;
        if (q0Var4 != null) {
            if (z2) {
                iC = s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - q0Var4.f30209b) / f10);
            } else {
                iC = iQ;
            }
            int iQ3 = nj.q(f11, iC, -(q0Var4.f30209b / 2));
            if (q0Var2 != null) {
                f15 = (1 - f11) * (q0Var2.f30208a - f14);
            }
            q1.p0.g(p0Var, q0Var4, af.x2.q(f15) + iQ2, iQ3);
        }
        q1.q0 q0Var5 = this.f24257e;
        if (q0Var5 != null) {
            q1.p0.g(p0Var, q0Var5, q0Var2 != null ? q0Var2.f30208a : 0, i4.e(z2, i4, iQ, q0Var4, q0Var5));
        }
        q1.q0 q0Var6 = this.f24258f;
        if (q0Var6 != null) {
            q1.p0.g(p0Var, q0Var6, (i10 - (q0Var3 != null ? q0Var3.f30208a : 0)) - q0Var6.f30208a, i4.e(z2, i4, iQ, q0Var4, q0Var6));
        }
        int i11 = (q0Var2 != null ? q0Var2.f30208a : 0) + (q0Var5 != null ? q0Var5.f30208a : 0);
        q1.q0 q0Var7 = this.C;
        q1.p0.g(p0Var, q0Var7, i11, i4.e(z2, i4, iQ, q0Var4, q0Var7));
        q1.q0 q0Var8 = this.E;
        if (q0Var8 != null) {
            q1.p0.g(p0Var, q0Var8, i11, i4.e(z2, i4, iQ, q0Var4, q0Var8));
        }
        if (q0Var != null) {
            q1.p0.g(p0Var, q0Var, 0, i4);
        }
        return vf.r.f34459a;
    }
}
