package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18833c;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.f18831a = i4;
        this.f18832b = obj;
        this.f18833c = obj2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18831a) {
            case 0:
                return AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$lambda$0((AndroidGetLifecycleFlow) this.f18832b, (AndroidGetLifecycleFlow$invoke$2$listener$1) this.f18833c);
            case 1:
                return CommonInitAwaitingGetHeaderBiddingToken.tokenSuccess$lambda$0((CommonInitAwaitingGetHeaderBiddingToken) this.f18832b, (String) this.f18833c);
            case 2:
                return LegacyLoadUseCase.loadSuccess$lambda$2((LegacyLoadUseCase) this.f18832b, (AdObject) this.f18833c);
            default:
                return LegacyLoadUseCase.loadFailure$lambda$3((LegacyLoadUseCase) this.f18832b, (LoadResult.Failure) this.f18833c);
        }
    }
}
