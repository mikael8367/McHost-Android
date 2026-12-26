package s;

import com.unity3d.services.UnityAdsConstants;
import l0.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f31760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f31761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w0 f31762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f31763d;

    public t(c0 c0Var, d0 d0Var, float f10, int i4) {
        f10 = (i4 & 4) != 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f10;
        k0 k0Var = new k0(f.f31709b);
        this.f31760a = c0Var;
        this.f31761b = d0Var;
        this.f31762c = l0.p.J(f10);
        this.f31763d = k0Var;
    }
}
