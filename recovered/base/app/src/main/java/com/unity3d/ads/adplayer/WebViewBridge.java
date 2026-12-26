package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.model.WebViewEvent;
import java.util.Map;
import xg.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface WebViewBridge {
    Map<String, kg.a> getExposedFunctions();

    t0 getOnInvocation();

    void handleCallback(String str, String str2, String str3);

    void handleInvocation(String str);

    Object request(String str, String str2, Object[] objArr, ag.c cVar);

    Object sendEvent(WebViewEvent webViewEvent, ag.c cVar);

    void setExposedFunctions(Map<String, ? extends kg.a> map);
}
