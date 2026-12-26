package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface BannerShowListener {
    void onClicked(BannerAd bannerAd);

    void onFailedToShow(BannerAd bannerAd, UnityAdsError unityAdsError);

    void onImpression(BannerAd bannerAd);
}
