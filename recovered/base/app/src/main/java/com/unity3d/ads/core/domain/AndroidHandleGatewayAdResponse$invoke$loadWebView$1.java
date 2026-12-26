package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.PreloadedWebView;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import kotlin.jvm.internal.m;
import vf.r;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$loadWebView$1", f = "AndroidHandleGatewayAdResponse.kt", l = {214, 215}, m = "invokeSuspend")
public final class AndroidHandleGatewayAdResponse$invoke$loadWebView$1 extends cg.i implements kg.e {
    final /* synthetic */ DiagnosticEventRequestOuterClass.DiagnosticAdType $adType;
    final /* synthetic */ AdObject $eagerAdObject;
    final /* synthetic */ String $eagerBase64ImpressionConfig;
    final /* synthetic */ AdResponseOuterClass.AdResponse $response;
    final /* synthetic */ String $webViewUrl;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleGatewayAdResponse$invoke$loadWebView$1(AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, AdObject adObject, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, AdResponseOuterClass.AdResponse adResponse, String str, String str2, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidHandleGatewayAdResponse;
        this.$eagerAdObject = adObject;
        this.$adType = diagnosticAdType;
        this.$response = adResponse;
        this.$eagerBase64ImpressionConfig = str;
        this.$webViewUrl = str2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        AndroidHandleGatewayAdResponse$invoke$loadWebView$1 androidHandleGatewayAdResponse$invoke$loadWebView$1 = new AndroidHandleGatewayAdResponse$invoke$loadWebView$1(this.this$0, this.$eagerAdObject, this.$adType, this.$response, this.$eagerBase64ImpressionConfig, this.$webViewUrl, cVar);
        androidHandleGatewayAdResponse$invoke$loadWebView$1.L$0 = obj;
        return androidHandleGatewayAdResponse$invoke$loadWebView$1;
    }

    @Override // kg.e
    public final Object invoke(WebViewContainer webViewContainer, ag.c cVar) {
        return ((AndroidHandleGatewayAdResponse$invoke$loadWebView$1) create(webViewContainer, cVar)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        WebViewBridge webViewBridge;
        AdPlayer adPlayer;
        Object objW;
        AdPlayer adPlayer2;
        WebViewBridge webViewBridge2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 == 1) {
                adPlayer = (AdPlayer) this.L$1;
                webViewBridge = (WebViewBridge) this.L$0;
                n5.y(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adPlayer2 = (AdPlayer) this.L$1;
                webViewBridge2 = (WebViewBridge) this.L$0;
                n5.y(obj);
                objW = obj;
            }
            return new PreloadedWebView(adPlayer2, webViewBridge2, (LoadEvent) objW);
        }
        n5.y(obj);
        WebViewContainer webViewContainer = (WebViewContainer) this.L$0;
        WebViewBridge webViewBridgeInvoke = this.this$0.getWebViewBridge.invoke(webViewContainer, this.this$0.adPlayerScope);
        AdPlayer adPlayerInvoke = this.this$0.getAdPlayer.invoke(webViewBridgeInvoke, webViewContainer, this.$eagerAdObject, this.$adType);
        AdObject adObjectCopy$default = AdObject.copy$default(this.$eagerAdObject, this.$eagerAdObject.getAdScope(), null, null, null, false, null, adPlayerInvoke, null, null, false, null, null, null, null, null, null, this.$eagerAdObject.getWebViewLessLoadingRequiredData(), 65470, null);
        HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.this$0.getHandleInvocationsFromAdViewer;
        ByteString adData = this.$response.getAdData();
        m.e(adData, "getAdData(...)");
        String base64$default = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
        String str = this.$eagerBase64ImpressionConfig;
        m.c(str);
        ByteString adDataRefreshToken = this.$response.getAdDataRefreshToken();
        m.e(adDataRefreshToken, "getAdDataRefreshToken(...)");
        webViewBridgeInvoke.setExposedFunctions(handleInvocationsFromAdViewer.invoke(base64$default, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null), str, adObjectCopy$default));
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this.this$0;
        AdObject adObject = this.$eagerAdObject;
        String str2 = this.$webViewUrl;
        this.L$0 = webViewBridgeInvoke;
        this.L$1 = adPlayerInvoke;
        this.label = 1;
        if (androidHandleGatewayAdResponse.loadUrl(adObject, str2, webViewContainer, this) != aVar) {
            webViewBridge = webViewBridgeInvoke;
            adPlayer = adPlayerInvoke;
        }
        return aVar;
        xg.g onLoadEvent = adPlayer.getOnLoadEvent();
        this.L$0 = webViewBridge;
        this.L$1 = adPlayer;
        this.label = 2;
        objW = k.w(onLoadEvent, this);
        if (objW != aVar) {
            adPlayer2 = adPlayer;
            webViewBridge2 = webViewBridge;
            return new PreloadedWebView(adPlayer2, webViewBridge2, (LoadEvent) objW);
        }
        return aVar;
    }
}
