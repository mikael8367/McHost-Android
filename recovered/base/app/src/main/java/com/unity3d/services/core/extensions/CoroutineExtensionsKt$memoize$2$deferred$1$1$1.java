package com.unity3d.services.core.extensions;

import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import kg.c;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2$deferred$1$1$1", f = "CoroutineExtensions.kt", l = {41}, m = "invokeSuspend")
public final class CoroutineExtensionsKt$memoize$2$deferred$1$1$1 extends i implements kg.e {
    final /* synthetic */ c $action;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$memoize$2$deferred$1$1$1(c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.$action = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(this.$action, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2840a;
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        c cVar = this.$action;
        this.label = 1;
        Object objInvoke = cVar.invoke(this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$action.invoke(this);
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((CoroutineExtensionsKt$memoize$2$deferred$1$1$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
