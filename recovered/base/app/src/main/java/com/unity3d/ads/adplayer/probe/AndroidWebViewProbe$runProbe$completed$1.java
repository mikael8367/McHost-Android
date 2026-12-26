package com.unity3d.ads.adplayer.probe;

import ag.c;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import ug.c0;
import ug.s;
import ug.t;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$completed$1", f = "AndroidWebViewProbe.kt", l = {88}, m = "invokeSuspend")
public final class AndroidWebViewProbe$runProbe$completed$1 extends i implements kg.e {
    final /* synthetic */ s $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewProbe$runProbe$completed$1(s sVar, c cVar) {
        super(2, cVar);
        this.$result = sVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new AndroidWebViewProbe$runProbe$completed$1(this.$result, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            s sVar = this.$result;
            this.label = 1;
            if (((t) sVar).m(this) == aVar) {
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
        return ((AndroidWebViewProbe$runProbe$completed$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
