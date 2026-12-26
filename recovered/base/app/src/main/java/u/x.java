package u;

import com.unity3d.services.UnityAdsConstants;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f33179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f33180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f33181c;

    public x(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f33179a = t0Var;
        this.f33180b = t0Var2;
        this.f33181c = t0Var3;
    }

    @Override // u.r0
    public final void d(s1.h0 h0Var) {
        h0Var.a();
        f1.b bVar = h0Var.f31833a;
        if (((Boolean) this.f33179a.getValue()).booleanValue()) {
            f1.d.s(h0Var, d1.u.c(0.3f, d1.u.f19344b), 0L, bVar.f(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 122);
        } else if (((Boolean) this.f33180b.getValue()).booleanValue() || ((Boolean) this.f33181c.getValue()).booleanValue()) {
            f1.d.s(h0Var, d1.u.c(0.1f, d1.u.f19344b), 0L, bVar.f(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 122);
        }
    }
}
