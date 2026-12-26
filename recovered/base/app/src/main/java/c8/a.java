package c8;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.MobileAds;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract p7.r getSDKVersionInfo();

    public abstract p7.r getVersionInfo();

    public abstract void initialize(Context context, b bVar, List<m> list);

    public void loadAppOpenAd(h hVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support app open ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }

    public void loadBannerAd(k kVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support banner ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }

    public void loadInterstitialAd(p pVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support interstitial ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }

    @Deprecated
    public void loadNativeAd(r rVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support native ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }

    public void loadNativeAdMapper(r rVar, e eVar) throws RemoteException {
        throw new RemoteException("Method is not found");
    }

    public void loadRewardedAd(u uVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support rewarded ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }

    public void loadRewardedInterstitialAd(u uVar, e eVar) {
        eVar.h(new u8.m(7, getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), MobileAds.ERROR_DOMAIN, null, 4));
    }
}
