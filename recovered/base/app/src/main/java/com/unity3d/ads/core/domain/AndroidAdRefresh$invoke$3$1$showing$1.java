package com.unity3d.ads.core.domain;

import cf.n5;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import ug.c0;
import vf.r;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1$showing$1", f = "AndroidAdRefresh.kt", l = {39}, m = "invokeSuspend")
public final class AndroidAdRefresh$invoke$3$1$showing$1 extends cg.i implements kg.e {
    final /* synthetic */ AdObject $adObject;
    int label;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1$showing$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.a implements kg.e {
        public AnonymousClass1(Object obj) {
            super(2, 4, AdObjectState.class, obj, "equals", "equals(Ljava/lang/Object;)Z");
        }

        @Override // kg.e
        public final Object invoke(Object obj, ag.c cVar) {
            return AndroidAdRefresh$invoke$3$1$showing$1.invokeSuspend$equals((AdObjectState) this.receiver, obj, cVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAdRefresh$invoke$3$1$showing$1(AdObject adObject, ag.c cVar) {
        super(2, cVar);
        this.$adObject = adObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$equals(AdObjectState adObjectState, Object obj, ag.c cVar) {
        return Boolean.valueOf(adObjectState.equals(obj));
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidAdRefresh$invoke$3$1$showing$1(this.$adObject, cVar);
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
        q0 state = this.$adObject.getState();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(AdObjectState.SHOWING);
        this.label = 1;
        Object objP = k.p(state, anonymousClass1, this);
        return objP == aVar ? aVar : objP;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidAdRefresh$invoke$3$1$showing$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
