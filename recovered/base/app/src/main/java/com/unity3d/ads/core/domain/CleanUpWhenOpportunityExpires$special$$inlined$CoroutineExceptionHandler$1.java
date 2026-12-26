package com.unity3d.ads.core.domain;

import ug.a0;
import ug.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 extends ag.a implements a0 {
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(z zVar, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires) {
        super(zVar);
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // ug.a0
    public void handleException(ag.h hVar, Throwable th2) {
        this.this$0.logger.debug("CleanUpExpiredOpportunity: " + th2.getMessage());
    }
}
