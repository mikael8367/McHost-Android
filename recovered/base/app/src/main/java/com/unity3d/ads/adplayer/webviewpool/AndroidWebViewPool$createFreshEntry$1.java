package com.unity3d.ads.adplayer.webviewpool;

import cg.c;
import cg.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {136}, m = "createFreshEntry$suspendImpl")
public final class AndroidWebViewPool$createFreshEntry$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidWebViewPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewPool$createFreshEntry$1(AndroidWebViewPool androidWebViewPool, ag.c cVar) {
        super(cVar);
        this.this$0 = androidWebViewPool;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AndroidWebViewPool.createFreshEntry$suspendImpl(this.this$0, this);
    }
}
