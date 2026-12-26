package com.unity3d.ads.core.domain;

import cf.n5;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1", f = "AndroidBuildHeaderBiddingToken.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE}, m = "invokeSuspend")
public final class AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1 extends cg.i implements kg.e {
    int label;
    final /* synthetic */ AndroidBuildHeaderBiddingToken this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1(AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidBuildHeaderBiddingToken;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1(this.this$0, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        GetClientInfo getClientInfo = this.this$0.getClientInfo;
        this.label = 1;
        Object objInvoke = getClientInfo.invoke(this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidBuildHeaderBiddingToken$invoke$2$pendingClientInfo$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
