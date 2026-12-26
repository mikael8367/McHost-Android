package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18830b;

    public /* synthetic */ a(Object obj, int i4) {
        this.f18829a = i4;
        this.f18830b = obj;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18829a) {
            case 0:
                return AndroidGetClientInfo.baseClientInfo_delegate$lambda$2((AndroidGetClientInfo) this.f18830b);
            case 1:
                return ((AndroidGetInitModuleListeners) this.f18830b).discover();
            case 2:
                return AndroidGetIsAdActivity.activities_delegate$lambda$1((AndroidGetIsAdActivity) this.f18830b);
            case 3:
                return CommonInitAwaitingGetHeaderBiddingToken.tokenFailure$lambda$4((CommonInitAwaitingGetHeaderBiddingToken) this.f18830b);
            default:
                return Integer.valueOf(((SessionRepository) this.f18830b).getHeaderBiddingTokenCounter());
        }
    }
}
