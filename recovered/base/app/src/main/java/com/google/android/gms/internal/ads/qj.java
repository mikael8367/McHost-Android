package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum qj implements hp1 {
    AD_INITIATER_UNSPECIFIED(0),
    BANNER(1),
    DFP_BANNER(2),
    INTERSTITIAL(3),
    DFP_INTERSTITIAL(4),
    NATIVE_EXPRESS(5),
    AD_LOADER(6),
    REWARD_BASED_VIDEO_AD(7),
    BANNER_SEARCH_ADS(8),
    GOOGLE_MOBILE_ADS_SDK_ADAPTER(9),
    APP_OPEN(10),
    REWARDED_INTERSTITIAL(11);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12070a;

    qj(int i4) {
        this.f12070a = i4;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f12070a);
    }

    @Override // com.google.android.gms.internal.ads.hp1
    public final int zza() {
        return this.f12070a;
    }
}
