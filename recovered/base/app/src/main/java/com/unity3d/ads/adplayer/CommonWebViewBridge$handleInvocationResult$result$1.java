package com.unity3d.ads.adplayer;

import cf.n5;
import cg.i;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$result$1", f = "CommonWebViewBridge.kt", l = {158}, m = "invokeSuspend")
public final class CommonWebViewBridge$handleInvocationResult$result$1 extends i implements kg.e {
    final /* synthetic */ ExposedFunction $handler;
    final /* synthetic */ Invocation $invocation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonWebViewBridge$handleInvocationResult$result$1(ExposedFunction exposedFunction, Invocation invocation, ag.c cVar) {
        super(2, cVar);
        this.$handler = exposedFunction;
        this.$invocation = invocation;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new CommonWebViewBridge$handleInvocationResult$result$1(this.$handler, this.$invocation, cVar);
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
        ExposedFunction exposedFunction = this.$handler;
        Object[] parameters = this.$invocation.getParameters();
        this.label = 1;
        Object objInvoke = exposedFunction.invoke(parameters, this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((CommonWebViewBridge$handleInvocationResult$result$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
