package x9;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final la.s f35652a;

    static {
        la.d dVar = la.g.f26565b;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        af.x2.d(objArr, 24);
        f35652a = la.g.i(objArr, 24);
    }

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final boolean b(com.google.android.gms.internal.measurement.g0 g0Var, la.x xVar, la.x xVar2, la.a0 a0Var, char[] cArr, int i4, int i10, int i11, String str, String str2, String str3, boolean z2, boolean z8) {
        m3 m3Var;
        char c10;
        int iC = c(g0Var);
        if (iC > 0 && (i10 != 1 || i4 != 1)) {
            cArr[iC] = '2';
        }
        if (g(g0Var, xVar2) == com.google.android.gms.internal.measurement.h0.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c10 = '3';
        } else {
            if (g0Var == com.google.android.gms.internal.measurement.g0.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i11 == 1 && a0Var.f26556d.equals(str)) {
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = '1';
                }
                return true;
            }
            if (xVar.containsKey(g0Var) && (m3Var = (m3) xVar.get(g0Var)) != null) {
                int iOrdinal = m3Var.ordinal();
                com.google.android.gms.internal.measurement.h0 h0Var = com.google.android.gms.internal.measurement.h0.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (iOrdinal != 0) {
                    com.google.android.gms.internal.measurement.h0 h0Var2 = com.google.android.gms.internal.measurement.h0.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return g(g0Var, xVar2) == h0Var ? f(g0Var, cArr, str3, z8) : e(g0Var, cArr, str2, z2);
                        }
                        if (iOrdinal == 3) {
                            return g(g0Var, xVar2) == h0Var2 ? e(g0Var, cArr, str2, z2) : f(g0Var, cArr, str3, z8);
                        }
                        c10 = '0';
                    } else if (g(g0Var, xVar2) != h0Var2) {
                        return f(g0Var, cArr, str3, z8);
                    }
                } else if (g(g0Var, xVar2) != h0Var) {
                    return e(g0Var, cArr, str2, z2);
                }
                c10 = '8';
            } else {
                c10 = '0';
            }
        }
        if (iC <= 0 || cArr[iC] == '2') {
            return false;
        }
        cArr[iC] = c10;
        return false;
    }

    public static final int c(com.google.android.gms.internal.measurement.g0 g0Var) {
        if (g0Var == com.google.android.gms.internal.measurement.g0.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (g0Var == com.google.android.gms.internal.measurement.g0.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (g0Var == com.google.android.gms.internal.measurement.g0.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return g0Var == com.google.android.gms.internal.measurement.g0.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static final String d(com.google.android.gms.internal.measurement.g0 g0Var, String str, String str2) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < g0Var.zza()) ? "0" : String.valueOf(str.charAt(g0Var.zza() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= g0Var.zza()) {
            strValueOf = String.valueOf(str2.charAt(g0Var.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public static final boolean e(com.google.android.gms.internal.measurement.g0 g0Var, char[] cArr, String str, boolean z2) {
        char c10;
        int iC = c(g0Var);
        if (!z2) {
            c10 = '4';
        } else {
            if (str.length() >= g0Var.zza()) {
                char cCharAt = str.charAt(g0Var.zza() - 1);
                boolean z8 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '6' : '1';
                }
                return z8;
            }
            c10 = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c10;
        }
        return false;
    }

    public static final boolean f(com.google.android.gms.internal.measurement.g0 g0Var, char[] cArr, String str, boolean z2) {
        char c10;
        int iC = c(g0Var);
        if (!z2) {
            c10 = '5';
        } else {
            if (str.length() >= g0Var.zza()) {
                char cCharAt = str.charAt(g0Var.zza() - 1);
                boolean z8 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '7' : '1';
                }
                return z8;
            }
            c10 = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c10;
        }
        return false;
    }

    public static final com.google.android.gms.internal.measurement.h0 g(com.google.android.gms.internal.measurement.g0 g0Var, la.x xVar) {
        Object obj = xVar.get(g0Var);
        if (obj == null) {
            obj = com.google.android.gms.internal.measurement.h0.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (com.google.android.gms.internal.measurement.h0) obj;
    }
}
