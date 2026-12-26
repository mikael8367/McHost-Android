package j0;

import com.google.android.gms.internal.ads.b70;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c5 implements m1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f5 f24000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f24001b;

    public c5(f5 f5Var, kg.c cVar) {
        this.f24000a = f5Var;
        this.f24001b = cVar;
    }

    @Override // m1.a
    public final long K(int i4, long j) {
        float fE = c1.c.e(j);
        if (fE >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || i4 != 1) {
            return c1.c.f2936b;
        }
        b70 b70Var = this.f24000a.f24123b;
        float fE2 = b70Var.e(fE);
        l0.w0 w0Var = (l0.w0) b70Var.f6494h;
        float fH = Float.isNaN(w0Var.h()) ? 0.0f : w0Var.h();
        w0Var.i(fE2);
        return d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fE2 - fH);
    }

    @Override // m1.a
    public final Object Q(long j, long j10, ag.c cVar) {
        this.f24001b.invoke(new Float(m2.p.c(j10)));
        return new m2.p(j10);
    }

    @Override // m1.a
    public final long c0(int i4, long j, long j10) {
        if (i4 != 1) {
            return c1.c.f2936b;
        }
        b70 b70Var = this.f24000a.f24123b;
        float fE = b70Var.e(c1.c.e(j10));
        l0.w0 w0Var = (l0.w0) b70Var.f6494h;
        float fH = Float.isNaN(w0Var.h()) ? 0.0f : w0Var.h();
        w0Var.i(fE);
        return d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fE - fH);
    }

    @Override // m1.a
    public final Object r(long j, ag.c cVar) {
        float fC = m2.p.c(j);
        f5 f5Var = this.f24000a;
        float f10 = f5Var.f24123b.f();
        float fC2 = f5Var.f24123b.d().c();
        if (fC >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f10 <= fC2) {
            j = m2.p.f28126b;
        } else {
            this.f24001b.invoke(new Float(fC));
        }
        return new m2.p(j);
    }
}
