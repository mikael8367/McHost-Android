package com.google.ads.mediation.unity;

import com.unity3d.ads.UnityAds;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static u8.m a(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        int i4;
        int i10 = b.f5851b[unityAdsInitializationError.ordinal()];
        if (i10 == 1) {
            i4 = 301;
        } else if (i10 != 2) {
            i4 = i10 != 3 ? 300 : 303;
        } else {
            i4 = 302;
        }
        return new u8.m(i4, str, "com.unity3d.ads", null, 4);
    }

    public static u8.m b(UnityAds.UnityAdsLoadError unityAdsLoadError, String str) {
        int i4;
        int i10 = b.f5852c[unityAdsLoadError.ordinal()];
        if (i10 == 1) {
            i4 = 401;
        } else if (i10 == 2) {
            i4 = 402;
        } else if (i10 == 3) {
            i4 = 403;
        } else if (i10 != 4) {
            i4 = i10 != 5 ? CommonGatewayClient.CODE_400 : 405;
        } else {
            i4 = 404;
        }
        return new u8.m(i4, str, "com.unity3d.ads", null, 4);
    }

    public static u8.m c(UnityAds.UnityAdsShowError unityAdsShowError, String str) {
        int i4;
        switch (b.f5853d[unityAdsShowError.ordinal()]) {
            case 1:
                i4 = 501;
                break;
            case 2:
                i4 = 502;
                break;
            case 3:
                i4 = 503;
                break;
            case 4:
                i4 = 504;
                break;
            case 5:
                i4 = 505;
                break;
            case 6:
                i4 = 506;
                break;
            case 7:
                i4 = 507;
                break;
            case 8:
                i4 = 508;
                break;
            default:
                i4 = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                break;
        }
        return new u8.m(i4, str, "com.unity3d.ads", null, 4);
    }

    public static void d(p7.p pVar, MetaData metaData) {
        int i4 = pVar.f29755a;
        if (i4 == 1 || i4 != 0) {
            metaData.set("user.nonbehavioral", Boolean.TRUE);
        } else {
            metaData.set("user.nonbehavioral", Boolean.FALSE);
        }
        metaData.commit();
    }
}
