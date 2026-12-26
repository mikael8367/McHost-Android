package com.unity3d.ads.core.utils;

import ag.c;
import cf.n5;
import com.unity3d.ads.core.data.model.exception.ExposureException;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ContinuationFromCallback extends WebViewCallback {
    private final c continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuationFromCallback(c continuation) {
        super("", 0);
        m.f(continuation, "continuation");
        this.continuation = continuation;
    }

    @Override // com.unity3d.services.core.webview.bridge.WebViewCallback
    public void error(Enum<?> r7, Object... params) {
        m.f(params, "params");
        this.continuation.resumeWith(n5.i(new ExposureException("Invocation failed with: " + r7, params)));
    }

    @Override // com.unity3d.services.core.webview.bridge.WebViewCallback
    public void invoke(Object... params) {
        m.f(params, "params");
        this.continuation.resumeWith(params);
    }
}
