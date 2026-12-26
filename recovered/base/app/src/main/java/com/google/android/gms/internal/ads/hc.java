package com.google.android.gms.internal.ads;

import com.unity3d.services.core.device.MimeTypes;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hc {
    public static int A(int i4, int i10, int i11, int i12) {
        return com.google.android.gms.internal.play_billing.u1.F(i4) + i10 + i11 + i12;
    }

    public static int B(int i4, int i10, int i11) {
        return com.google.android.gms.internal.play_billing.u1.F(i4) + i10 + i11;
    }

    public static /* synthetic */ String C(int i4) {
        switch (i4) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String D(int i4) {
        switch (i4) {
            case 1:
                return "UNKNOWN_KEYMATERIAL";
            case 2:
                return "SYMMETRIC";
            case 3:
                return "ASYMMETRIC_PRIVATE";
            case 4:
                return "ASYMMETRIC_PUBLIC";
            case 5:
                return "REMOTE";
            case 6:
                return "UNRECOGNIZED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String E(int i4) {
        switch (i4) {
            case 1:
                return "UNKNOWN_PREFIX";
            case 2:
                return "TINK";
            case 3:
                return "LEGACY";
            case 4:
                return "RAW";
            case 5:
                return "CRUNCHY";
            case 6:
                return "WITH_ID_REQUIREMENT";
            case 7:
                return "UNRECOGNIZED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int a(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static final boolean b(int i4) {
        Boolean bool;
        if (!com.google.android.gms.internal.p000firebaseauthapi.q5.a()) {
            return true;
        }
        try {
            bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            com.google.android.gms.internal.p000firebaseauthapi.q5.f16748a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    public static final boolean c(int i4) {
        return !com.google.android.gms.internal.p000firebaseauthapi.q5.a();
    }

    public static final int d(int i4) {
        if (i4 == 7) {
            com.google.android.gms.internal.p000firebaseauthapi.w1.c();
            throw null;
        }
        switch (i4) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return -1;
            default:
                throw null;
        }
    }

    public static final int e(int i4) {
        if (i4 == 5) {
            com.google.android.gms.internal.p000firebaseauthapi.w1.c();
            throw null;
        }
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 3) {
            return 2;
        }
        if (i4 == 4) {
            return 3;
        }
        if (i4 == 5) {
            return -1;
        }
        throw null;
    }

    public static int f(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 3;
        }
        if (i4 == 3) {
            return 4;
        }
        if (i4 != 4) {
            return i4 != 5 ? 0 : 6;
        }
        return 5;
    }

    public static int g(int i4) {
        switch (i4) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            default:
                return 0;
        }
    }

    public static int h(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        if (i4 != 2) {
            return i4 != 1000 ? 0 : 4;
        }
        return 3;
    }

    public static int i(int i4) {
        switch (i4) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i4) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case 22:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ String j(int i4) {
        switch (i4) {
            case 1:
                return "api-call";
            case 2:
                return "dynamite-enter";
            case 3:
                return "read-from-disk-start";
            case 4:
                return "read-from-disk-end";
            case 5:
                return "client-signals-start";
            case 6:
                return "client-signals-end";
            case 7:
                return "service-connected";
            case 8:
                return "gms-signals-start";
            case 9:
                return "gms-signals-end";
            case 10:
                return "get-signals-sdkcore-start";
            case 11:
                return "get-signals-sdkcore-end";
            case 12:
                return "get-ad-dictionary-sdkcore-start";
            case 13:
                return "get-ad-dictionary-sdkcore-end";
            case 14:
                return "http-response-ready";
            case 15:
                return "scar-preloader-ready";
            case 16:
                return "scar-preloader-processing-done";
            case 17:
                return "normalize-ad-response-start";
            case 18:
                return "normalize-ad-response-end";
            case 19:
                return "binder-call-start";
            case 20:
                return "server-response-parse-start";
            case 21:
                return "rendering-start";
            case 22:
                return "public-api-callback";
            case 23:
                return "rendering-native-ads-native-js-webview-start";
            case 24:
                return "rendering-native-ads-preprocess-start";
            case 25:
                return "rendering-native-ads-preprocess-end";
            case 26:
                return "rendering-native-assets-loading-start";
            case 27:
                return "rendering-native-assets-loading-end";
            case 28:
                return "rendering-webview-creation-start";
            case 29:
                return "rendering-webview-creation-end";
            case 30:
                return "rendering-ad-component-creation-end";
            case 31:
                return "rendering-configure-webview-start";
            case 32:
                return "rendering-configure-webview-end";
            case 33:
                return "rendering-webview-load-html-start";
            case 34:
                return "rendering-webview-load-html-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                return "type2-fetch-start";
            case 36:
                return "type2-fetch-end";
            case 37:
                return "sod-validation-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                return "sod-validation-end";
            case 39:
                return "sod-cache-key-start";
            case 40:
                return "sod-cache-key-end";
            case 41:
                return "sod-read-and-remove-start";
            case 42:
                return "sod-read-and-remove-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                return "sod-decode-start";
            case 44:
                return "sod-decode-end";
            case 45:
                return "native-assets-loading-basic-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                return "native-assets-loading-basic-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                return "native-assets-loading-image-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                return "native-assets-loading-image-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                return "native-assets-loading-image-composition-start";
            case 50:
                return "native-assets-loading-image-composition-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                return "native-assets-loading-logo-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                return "native-assets-loading-logo-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                return "native-assets-loading-icon-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                return "native-assets-loading-icon-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                return "native-assets-loading-attribution-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                return "native-assets-loading-attribution-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                return "native-assets-loading-video-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                return "native-assets-loading-video-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                return "native-assets-loading-video-composition-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                return "native-assets-loading-media-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                return "native-assets-loading-media-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                return "native-assets-loading-custom-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                return "native-assets-loading-custom-end";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                return "native-assets-loading-omid-start";
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                return "native-assets-loading-omid-end";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String k(int i4) {
        if (i4 == 1) {
            return "htmlDisplay";
        }
        if (i4 == 2) {
            return "nativeDisplay";
        }
        if (i4 == 3) {
            return MimeTypes.BASE_TYPE_VIDEO;
        }
        throw null;
    }

    public static /* synthetic */ int l(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 3) {
            return 2;
        }
        if (i4 == 4) {
            return 1000;
        }
        throw null;
    }

    public static /* synthetic */ String m(int i4) {
        if (i4 == 1) {
            return "beginToRender";
        }
        if (i4 == 2) {
            return "definedByJavascript";
        }
        if (i4 == 3) {
            return "onePixel";
        }
        if (i4 == 4) {
            return "unspecified";
        }
        throw null;
    }

    public static /* synthetic */ int n(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 3) {
            return 1000;
        }
        throw null;
    }

    public static /* synthetic */ int o(int i4) {
        switch (i4) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    public static int p(int i4, int i10, int i11) {
        int i12 = i4 / i10;
        return i12 + i12 + i11;
    }

    public static int q(int i4, int i10, int i11, int i12) {
        return ((i4 + i10) - i11) + i12;
    }

    public static int r(int i4, int i10, int i11, int i12, int i13) {
        return Math.max(((i4 * i10) / i11) + i12, i13);
    }

    public static com.google.android.gms.internal.measurement.p1 s(com.google.android.gms.internal.measurement.p1 p1Var) {
        int size = p1Var.size();
        return p1Var.zzg(size + size);
    }

    public static String t(int i4, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i4 + str4;
    }

    public static void u(b9.a aVar, qe0 qe0Var, String str) {
        aVar.getClass();
        qe0Var.c(System.currentTimeMillis(), str);
    }

    public static int v(int i4, int i10, int i11) {
        return com.google.android.gms.internal.consent_sdk.k5.h(i4) + i10 + i11;
    }

    public static int w(int i4, int i10, int i11, int i12) {
        return com.google.android.gms.internal.consent_sdk.k5.h(i4) + i10 + i11 + i12;
    }

    public static int x(int i4, int i10, int i11) {
        return com.google.android.gms.internal.p000firebaseauthapi.m1.r(i4) + i10 + i11;
    }

    public static int y(int i4, int i10, int i11, int i12) {
        return com.google.android.gms.internal.measurement.w0.p(i4) + i10 + i11 + i12;
    }

    public static int z(int i4, int i10, int i11) {
        return com.google.android.gms.internal.measurement.w0.p(i4) + i10 + i11;
    }
}
