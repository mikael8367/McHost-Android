package com.unity3d.services.core.extensions;

import com.unity3d.services.UnityAdsConstants;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class StringExtensionsKt {
    public static final String toUnityMessage(String str) {
        return (str == null || str.length() == 0) ? "[Unity Ads] Internal error" : c.h(UnityAdsConstants.Messages.MSG_UNITY_BASE, str);
    }
}
