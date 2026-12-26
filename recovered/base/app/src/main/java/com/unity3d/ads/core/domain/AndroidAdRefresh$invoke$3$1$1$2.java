package com.unity3d.ads.core.domain;

import cf.n5;
import ug.h0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1$1$2", f = "AndroidAdRefresh.kt", l = {}, m = "invokeSuspend")
public final class AndroidAdRefresh$invoke$3$1$1$2 extends cg.i implements kg.e {
    final /* synthetic */ h0 $showing;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAdRefresh$invoke$3$1$1$2(h0 h0Var, ag.c cVar) {
        super(2, cVar);
        this.$showing = h0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidAdRefresh$invoke$3$1$1$2(this.$showing, cVar);
    }

    public final Object invoke(Object obj, ag.c cVar) {
        return ((AndroidAdRefresh$invoke$3$1$1$2) create(new vf.i(obj), cVar)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        this.$showing.cancel(null);
        return r.f34459a;
    }

    @Override // kg.e
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((vf.i) obj).f34448a, (ag.c) obj2);
    }
}
