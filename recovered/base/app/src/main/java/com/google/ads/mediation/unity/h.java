package com.google.ads.mediation.unity;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;
import java.util.Arrays;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f5855a;

    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    public final void a(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        if (UnityAds.isInitialized()) {
            iUnityAdsInitializationListener.onInitializationComplete();
            return;
        }
        String string = "";
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int i4 = -1;
        try {
            i4 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException e10) {
            Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_gdprApplies as an integer. Did your CMP write it correctly?", e10);
        }
        char c10 = 1;
        if (i4 == 1) {
            try {
                string = defaultSharedPreferences.getString("IABTCF_AddtlConsent", "");
            } catch (ClassCastException e11) {
                Log.w(UnityMediationAdapter.TAG, "Could not parse IABTCF_AddtlConsent as a string. Did your CMP write it correctly?", e11);
            }
            if (!TextUtils.isEmpty(string)) {
                String strValueOf = String.valueOf(UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID);
                String[] strArrSplit = string.split("~");
                try {
                    int i10 = Integer.parseInt(strArrSplit[0]);
                    if (i10 == 1) {
                        String str2 = UnityMediationAdapter.TAG;
                        Log.w(str2, "The IABTCF_AddtlConsent string uses version 1 of Google’s Additional Consent spec. Version 1 does not report vendors to whom the user denied consent. To detect vendors that the user denied consent, upgrade to a CMP that supports version 2 of Google's Additional Consent technical specification.");
                        if (strArrSplit.length != 1) {
                            if (strArrSplit.length != 2) {
                                Log.w(str2, "Could not parse the IABTCF_AddtlConsent string: \"" + string + "\". String had more parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?");
                            } else if (Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf)) {
                                c10 = 2;
                            }
                        }
                    } else if (i10 < 2) {
                        Log.w(UnityMediationAdapter.TAG, f0.o("Could not parse the IABTCF_AddtlConsent string: \"", string, "\". Spec version was unexpected. Did your CMP write IABTCF_AddtlConsent correctly?"));
                    } else if (strArrSplit.length < 3) {
                        Log.w(UnityMediationAdapter.TAG, f0.o("Could not parse the IABTCF_AddtlConsent string: \"", string, "\". String had less parts than expected. Did your CMP write IABTCF_AddtlConsent correctly?"));
                    } else {
                        String[] strArrSplit2 = strArrSplit[2].split("\\.");
                        if (!strArrSplit2[0].equals("dv")) {
                            Log.w(UnityMediationAdapter.TAG, f0.o("Could not parse the IABTCF_AddtlConsent string: \"", string, "\". Expected disclosed vendors part to have the string \"dv.\". Did your CMP write IABTCF_AddtlConsent correctly?"));
                        } else if (Arrays.asList(strArrSplit[1].split("\\.")).contains(strValueOf)) {
                            c10 = 2;
                        } else if (Arrays.asList(strArrSplit2).contains(strValueOf)) {
                            c10 = 3;
                        }
                    }
                } catch (Exception e12) {
                    Log.w(UnityMediationAdapter.TAG, "Could not parse the IABTCF_AddtlConsent spec version. Did your CMP write it correctly?", e12);
                }
            }
        }
        if (c10 == 2) {
            MetaData metaData = new MetaData(context);
            metaData.set("gdpr.consent", Boolean.TRUE);
            metaData.commit();
        } else if (c10 == 3) {
            MetaData metaData2 = new MetaData(context);
            metaData2.set("gdpr.consent", Boolean.FALSE);
            metaData2.commit();
        }
        MediationMetaData mediationMetaData = new MediationMetaData(context);
        mediationMetaData.setName("AdMob");
        mediationMetaData.setVersion(UnityAds.getVersion());
        mediationMetaData.set("adapter_version", "4.21.0.0");
        mediationMetaData.commit();
        UnityAds.initialize(context, str, false, iUnityAdsInitializationListener);
    }
}
