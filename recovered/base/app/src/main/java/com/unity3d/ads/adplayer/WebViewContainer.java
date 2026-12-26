package com.unity3d.ads.adplayer;

import android.webkit.WebView;
import org.json.JSONArray;
import xg.f1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface WebViewContainer {
    Object addJavascriptInterface(WebViewBridge webViewBridge, String str, ag.c cVar);

    Object destroy(ag.c cVar);

    Object evaluateJavascript(HandlerType handlerType, JSONArray jSONArray, ag.c cVar);

    f1 getLastInputEvent();

    WebView getWebView();

    f1 isRenderProcessGone();

    Object loadUrl(String str, ag.c cVar);
}
