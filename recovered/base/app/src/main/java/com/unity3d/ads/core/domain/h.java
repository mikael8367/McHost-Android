package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.Listeners;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Listeners f18844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18845c;

    public /* synthetic */ h(Listeners listeners, String str, int i4) {
        this.f18843a = i4;
        this.f18844b = listeners;
        this.f18845c = str;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18843a) {
            case 0:
                return LegacyShowUseCase.showClicked$lambda$7(this.f18844b, this.f18845c);
            case 1:
                return LegacyShowUseCase.showStarted$lambda$6(this.f18844b, this.f18845c);
            case 2:
                return LegacyShowUseCase.bannerLeftApplication$lambda$4(this.f18844b, this.f18845c);
            default:
                return LegacyShowUseCase.showReceivedReward$lambda$3(this.f18844b, this.f18845c);
        }
    }
}
