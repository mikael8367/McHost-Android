package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum cl implements hp1 {
    AD_FORMAT_TYPE_UNSPECIFIED(0),
    BANNER(1),
    INTERSTITIAL(2),
    NATIVE_EXPRESS(3),
    NATIVE_CONTENT(4),
    NATIVE_APP_INSTALL(5),
    NATIVE_CUSTOM_TEMPLATE(6),
    DFP_BANNER(7),
    DFP_INTERSTITIAL(8),
    REWARD_BASED_VIDEO_AD(9),
    BANNER_SEARCH_ADS(10);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6916a;

    cl(int i4) {
        this.f6916a = i4;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f6916a);
    }

    @Override // com.google.android.gms.internal.ads.hp1
    public final int zza() {
        return this.f6916a;
    }
}
