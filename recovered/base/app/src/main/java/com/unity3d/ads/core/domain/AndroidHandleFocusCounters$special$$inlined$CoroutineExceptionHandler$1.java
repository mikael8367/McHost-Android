package com.unity3d.ads.core.domain;

import ug.a0;
import ug.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1 extends ag.a implements a0 {
    final /* synthetic */ AndroidHandleFocusCounters this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1(z zVar, AndroidHandleFocusCounters androidHandleFocusCounters) {
        super(zVar);
        this.this$0 = androidHandleFocusCounters;
    }

    @Override // ug.a0
    public void handleException(ag.h hVar, Throwable th2) {
        this.this$0.logger.error("Unity Ads failed to handle a focus change", th2);
    }
}
