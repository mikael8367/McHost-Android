package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12100c;

    public /* synthetic */ qm0(int i4, Object obj, boolean z2) {
        this.f12098a = i4;
        this.f12099b = obj;
        this.f12100c = z2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        switch (this.f12098a) {
            case 0:
                String str = (String) this.f12099b;
                Bundle bundle = (Bundle) obj;
                if (str != null) {
                    Bundle bundleC = tt.c(bundle, "pii");
                    bundleC.putString("afai", str);
                    bundleC.putBoolean("is_afai_lat", this.f12100c);
                }
                break;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                bundle2.putString("gct", (String) this.f12099b);
                if (this.f12100c) {
                    bundle2.putString("de", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                }
                break;
            default:
                Bundle bundle3 = (Bundle) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.H6)).booleanValue()) {
                    bundle3.putBoolean("app_switched", this.f12100c);
                }
                v7.h3 h3Var = (v7.h3) this.f12099b;
                if (h3Var != null) {
                    int i4 = h3Var.f34107a;
                    if (i4 == 1) {
                        bundle3.putString("avo", "p");
                    } else if (i4 == 2) {
                        bundle3.putString("avo", "l");
                    }
                }
                break;
        }
    }
}
