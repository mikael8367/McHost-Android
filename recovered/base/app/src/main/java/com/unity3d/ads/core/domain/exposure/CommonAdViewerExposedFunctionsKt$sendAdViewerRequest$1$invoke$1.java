package com.unity3d.ads.core.domain.exposure;

import cg.c;
import cg.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1", f = "CommonAdViewerExposedFunctions.kt", l = {347}, m = "invoke")
public final class CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CommonAdViewerExposedFunctionsKt.C01151 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1(CommonAdViewerExposedFunctionsKt.C01151 c01151, ag.c cVar) {
        super(cVar);
        this.this$0 = c01151;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke((Object[]) null, (ag.c) this);
    }
}
