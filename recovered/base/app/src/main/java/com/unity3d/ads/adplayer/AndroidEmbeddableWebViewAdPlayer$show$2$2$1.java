package com.unity3d.ads.adplayer;

import cf.n5;
import cg.i;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$2$2$1", f = "AndroidEmbeddableWebViewAdPlayer.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE}, m = "invokeSuspend")
public final class AndroidEmbeddableWebViewAdPlayer$show$2$2$1 extends i implements kg.e {
    int label;
    final /* synthetic */ AndroidEmbeddableWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEmbeddableWebViewAdPlayer$show$2$2$1(AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidEmbeddableWebViewAdPlayer;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidEmbeddableWebViewAdPlayer$show$2$2$1(this.this$0, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer = this.this$0;
            this.label = 1;
            if (androidEmbeddableWebViewAdPlayer.destroy(this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidEmbeddableWebViewAdPlayer$show$2$2$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
