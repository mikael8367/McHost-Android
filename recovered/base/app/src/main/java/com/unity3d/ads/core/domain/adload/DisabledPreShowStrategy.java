package com.unity3d.ads.core.domain.adload;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import gatewayprotocol.v1.AdResponseOuterClass;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DisabledPreShowStrategy implements PreShowWebViewStrategy {
    private final AndroidGetWebViewContainerUseCase getWebViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy", f = "DisabledPreShowStrategy.kt", l = {18}, m = "acquireForShow")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisabledPreShowStrategy.this.acquireForShow(null, null, this);
        }
    }

    public DisabledPreShowStrategy(AndroidGetWebViewContainerUseCase getWebViewContainer) {
        m.f(getWebViewContainer, "getWebViewContainer");
        this.getWebViewContainer = getWebViewContainer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object acquireForShow(c0 c0Var, AdObject adObject, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objInvoke = anonymousClass1.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objInvoke);
            AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.getWebViewContainer;
            anonymousClass1.label = 1;
            objInvoke = androidGetWebViewContainerUseCase.invoke(c0Var, adObject, anonymousClass1);
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objInvoke);
        }
        return new WebViewContainerResult.OnDemand((AndroidWebViewContainer) objInvoke);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, ag.c cVar) {
        return r.f34459a;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) {
        return r.f34459a;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onShowComplete(AdObject adObject, ag.c cVar) {
        return r.f34459a;
    }
}
