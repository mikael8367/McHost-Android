package com.unity3d.services;

import ag.c;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import ug.c0;
import vf.d;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.services.UnityAdsSDK$fetchToken$token$1", f = "UnityAdsSDK.kt", l = {207}, m = "invokeSuspend")
public final class UnityAdsSDK$fetchToken$token$1 extends i implements kg.e {
    final /* synthetic */ d $getHeaderBiddingToken$delegate;
    final /* synthetic */ d $tokenNumberProvider$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$fetchToken$token$1(d dVar, d dVar2, c cVar) {
        super(2, cVar);
        this.$getHeaderBiddingToken$delegate = dVar;
        this.$tokenNumberProvider$delegate = dVar2;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new UnityAdsSDK$fetchToken$token$1(this.$getHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, cVar);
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
        GetHeaderBiddingToken getHeaderBiddingTokenFetchToken$lambda$14 = UnityAdsSDK.fetchToken$lambda$14(this.$getHeaderBiddingToken$delegate);
        int iInvoke = UnityAdsSDK.fetchToken$lambda$13(this.$tokenNumberProvider$delegate).invoke();
        this.label = 1;
        Object objInvoke$default = GetHeaderBiddingToken.DefaultImpls.invoke$default(getHeaderBiddingTokenFetchToken$lambda$14, iInvoke, null, this, 2, null);
        return objInvoke$default == aVar ? aVar : objInvoke$default;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, c cVar) {
        return ((UnityAdsSDK$fetchToken$token$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
