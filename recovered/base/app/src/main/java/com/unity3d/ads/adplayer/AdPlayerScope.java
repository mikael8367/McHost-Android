package com.unity3d.ads.adplayer;

import kotlin.jvm.internal.m;
import ug.a0;
import ug.c0;
import ug.e0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdPlayerScope implements c0 {
    private final /* synthetic */ c0 $$delegate_0;
    private final y defaultDispatcher;
    private final a0 sdkErrorHandler;

    public AdPlayerScope(y defaultDispatcher, a0 sdkErrorHandler) {
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(sdkErrorHandler, "sdkErrorHandler");
        this.$$delegate_0 = e0.b(defaultDispatcher.plus(sdkErrorHandler));
        this.defaultDispatcher = defaultDispatcher;
        this.sdkErrorHandler = sdkErrorHandler;
    }

    @Override // ug.c0
    public ag.h getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
