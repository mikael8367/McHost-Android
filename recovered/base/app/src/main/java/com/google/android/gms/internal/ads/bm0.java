package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6595b;

    public /* synthetic */ bm0(int i4, boolean z2) {
        this.f6594a = i4;
        this.f6595b = z2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        switch (this.f6594a) {
            case 0:
                ((Bundle) obj).putString("adid_p", true != this.f6595b ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                break;
            case 1:
                ((Bundle) obj).putBoolean("ibrr", this.f6595b);
                break;
            case 2:
                ((Bundle) obj).putBoolean("is_gbid", this.f6595b);
                break;
            default:
                Bundle bundle = (Bundle) obj;
                if (this.f6595b) {
                    bundle.putBoolean("sdk_prefetch", true);
                }
                break;
        }
    }
}
