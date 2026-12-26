package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tc0 implements ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u00 f13203b;

    public /* synthetic */ tc0(u00 u00Var, int i4) {
        this.f13202a = i4;
        this.f13203b = u00Var;
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final /* synthetic */ void s(di diVar) {
        switch (this.f13202a) {
            case 0:
                HashMap map = new HashMap();
                map.put("isVisible", true != diVar.j ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                this.f13203b.c("onAdVisibilityChanged", map);
                break;
            case 1:
                Rect rect = diVar.f7279d;
                this.f13203b.P().i(rect.left, rect.top);
                break;
            default:
                Rect rect2 = diVar.f7279d;
                this.f13203b.P().i(rect2.left, rect2.top);
                break;
        }
    }
}
