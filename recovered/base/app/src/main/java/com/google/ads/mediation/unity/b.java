package com.google.ads.mediation.unity;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.banners.BannerErrorCode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f5851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f5852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f5853d;

    static {
        int[] iArr = new int[UnityAds.UnityAdsShowError.values().length];
        f5853d = iArr;
        try {
            iArr[UnityAds.UnityAdsShowError.NOT_INITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.NOT_READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.VIDEO_PLAYER_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.INVALID_ARGUMENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.NO_CONNECTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.INTERNAL_ERROR.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f5853d[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr2 = new int[UnityAds.UnityAdsLoadError.values().length];
        f5852c = iArr2;
        try {
            iArr2[UnityAds.UnityAdsLoadError.INITIALIZE_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f5852c[UnityAds.UnityAdsLoadError.INTERNAL_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f5852c[UnityAds.UnityAdsLoadError.INVALID_ARGUMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f5852c[UnityAds.UnityAdsLoadError.NO_FILL.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f5852c[UnityAds.UnityAdsLoadError.TIMEOUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        int[] iArr3 = new int[UnityAds.UnityAdsInitializationError.values().length];
        f5851b = iArr3;
        try {
            iArr3[UnityAds.UnityAdsInitializationError.INTERNAL_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f5851b[UnityAds.UnityAdsInitializationError.INVALID_ARGUMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f5851b[UnityAds.UnityAdsInitializationError.AD_BLOCKER_DETECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        int[] iArr4 = new int[BannerErrorCode.values().length];
        f5850a = iArr4;
        try {
            iArr4[BannerErrorCode.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f5850a[BannerErrorCode.NATIVE_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            f5850a[BannerErrorCode.WEBVIEW_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            f5850a[BannerErrorCode.NO_FILL.ordinal()] = 4;
        } catch (NoSuchFieldError unused20) {
        }
    }
}
