package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.preferences.AndroidPreferences;
import kotlin.jvm.internal.m;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidUnityInfoDataSource {
    private final kg.a contextProvider;

    public AndroidUnityInfoDataSource(kg.a contextProvider) {
        m.f(contextProvider, "contextProvider");
        this.contextProvider = contextProvider;
    }

    private final String getPlayerPrefId(String str) {
        String packageName;
        String string;
        Context context = (Context) this.contextProvider.invoke();
        if (context == null || (packageName = context.getPackageName()) == null || (string = AndroidPreferences.getString(packageName.concat(".v2.playerprefs"), str)) == null || k.s0(string)) {
            return null;
        }
        return string;
    }

    public final String getUnityInstallationId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_INSTALLATION_ID);
    }

    public final String getUnityMegaSessionId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_MEGA_SESSION_ID);
    }
}
