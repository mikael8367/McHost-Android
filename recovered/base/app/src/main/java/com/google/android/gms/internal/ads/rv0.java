package com.google.android.gms.internal.ads;

import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 implements lv0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static rv0 f12538d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public hv0 f12540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kv0 f12541c;

    public static rv0 b() {
        if (f12538d == null) {
            rv0 rv0Var = new rv0();
            rv0Var.f12539a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            f12538d = rv0Var;
        }
        return f12538d;
    }

    @Override // com.google.android.gms.internal.ads.lv0
    public final void a(boolean z2) {
        if (z2) {
            cw0.f7018g.getClass();
            cw0.b();
            return;
        }
        cw0.f7018g.getClass();
        Handler handler = cw0.f7020i;
        if (handler != null) {
            handler.removeCallbacks(cw0.f7021k);
            cw0.f7020i = null;
        }
    }
}
