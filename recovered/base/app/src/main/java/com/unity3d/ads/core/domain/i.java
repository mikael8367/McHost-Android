package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.Listeners;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18846a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Listeners f18847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f18849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18850e;

    public /* synthetic */ i(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        this.f18847b = listeners;
        this.f18848c = str;
        this.f18850e = unityAdsShowError;
        this.f18849d = str2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18846a) {
            case 0:
                return LegacyShowUseCase.C00681.invokeSuspend$lambda$0(this.f18847b, this.f18848c, (UnityAds.UnityAdsShowError) this.f18850e, (String) this.f18849d);
            default:
                return LegacyShowUseCase.showCompleted$lambda$12(this.f18847b, this.f18848c, (ShowStatus) this.f18849d, (LegacyShowUseCase) this.f18850e);
        }
    }

    public /* synthetic */ i(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        this.f18847b = listeners;
        this.f18848c = str;
        this.f18849d = showStatus;
        this.f18850e = legacyShowUseCase;
    }
}
