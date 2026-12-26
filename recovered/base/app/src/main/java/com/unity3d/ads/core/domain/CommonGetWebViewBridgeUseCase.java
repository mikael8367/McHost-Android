package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.CommonWebViewBridge;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.log.Logger;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.p0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonGetWebViewBridgeUseCase implements GetWebViewBridgeUseCase {
    private final y dispatcher;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public CommonGetWebViewBridgeUseCase(y dispatcher, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        m.f(dispatcher, "dispatcher");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(logger, "logger");
        this.dispatcher = dispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
    }

    @Override // com.unity3d.ads.core.domain.GetWebViewBridgeUseCase
    public WebViewBridge invoke(WebViewContainer webViewContainer, c0 adPlayerScope) {
        m.f(webViewContainer, "webViewContainer");
        m.f(adPlayerScope, "adPlayerScope");
        return new CommonWebViewBridge(this.dispatcher, webViewContainer, adPlayerScope, this.sendDiagnosticEvent, this.logger);
    }

    public CommonGetWebViewBridgeUseCase(y yVar, SendDiagnosticEvent sendDiagnosticEvent, Logger logger, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? p0.f33590a : yVar, sendDiagnosticEvent, logger);
    }
}
