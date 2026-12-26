package com.unity3d.ads.adplayer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f18801b;

    public /* synthetic */ d(byte[] bArr, int i4) {
        this.f18800a = i4;
        this.f18801b = bArr;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18800a) {
            case 0:
                return WebViewAdPlayer.sendUserConsentChange$lambda$21(this.f18801b);
            case 1:
                return WebViewAdPlayer.sendPrivacyFsmChange$lambda$22(this.f18801b);
            default:
                return WebViewAdPlayer.onAllowedPiiChange$lambda$24(this.f18801b);
        }
    }
}
