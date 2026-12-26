package com.unity3d.ads.core.domain.adload;

import ag.c;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$3$1", f = "EagerPreloadOnLoadStrategy.kt", l = {79}, m = "invokeSuspend")
public final class EagerPreloadOnLoadStrategy$onLoadSuccess$3$1 extends i implements kg.e {
    final /* synthetic */ AndroidWebViewContainer $container;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(AndroidWebViewContainer androidWebViewContainer, c cVar) {
        super(2, cVar);
        this.$container = androidWebViewContainer;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(this.$container, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            AndroidWebViewContainer androidWebViewContainer = this.$container;
            this.label = 1;
            if (androidWebViewContainer.destroy(this) == aVar) {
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
    public final Object invoke(c0 c0Var, c cVar) {
        return ((EagerPreloadOnLoadStrategy$onLoadSuccess$3$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
