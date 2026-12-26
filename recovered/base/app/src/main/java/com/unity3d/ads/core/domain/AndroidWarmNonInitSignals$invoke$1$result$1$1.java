package com.unity3d.ads.core.domain;

import cf.n5;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1$result$1$1", f = "AndroidWarmNonInitSignals.kt", l = {}, m = "invokeSuspend")
public final class AndroidWarmNonInitSignals$invoke$1$result$1$1 extends cg.i implements kg.e {
    int label;
    final /* synthetic */ AndroidWarmNonInitSignals this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWarmNonInitSignals$invoke$1$result$1$1(AndroidWarmNonInitSignals androidWarmNonInitSignals, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidWarmNonInitSignals;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidWarmNonInitSignals$invoke$1$result$1$1(this.this$0, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        this.this$0.privacyDeviceInfoDataSource.warmUp();
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidWarmNonInitSignals$invoke$1$result$1$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
