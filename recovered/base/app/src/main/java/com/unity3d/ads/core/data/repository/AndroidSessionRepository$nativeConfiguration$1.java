package com.unity3d.ads.core.data.repository;

import cf.n5;
import cg.e;
import cg.i;
import ug.c0;
import vf.r;
import xg.g;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$nativeConfiguration$1", f = "AndroidSessionRepository.kt", l = {224}, m = "invokeSuspend")
public final class AndroidSessionRepository$nativeConfiguration$1 extends i implements kg.e {
    int label;
    final /* synthetic */ AndroidSessionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidSessionRepository$nativeConfiguration$1(AndroidSessionRepository androidSessionRepository, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidSessionRepository;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidSessionRepository$nativeConfiguration$1(this.this$0, cVar);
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
        g gVar = this.this$0.persistedNativeConfiguration;
        this.label = 1;
        Object objO = k.o(gVar, this);
        return objO == aVar ? aVar : objO;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidSessionRepository$nativeConfiguration$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
