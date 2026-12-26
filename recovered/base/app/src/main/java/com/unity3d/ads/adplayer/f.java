package com.unity3d.ads.adplayer;

import l0.o0;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f18805b;

    public /* synthetic */ f(int i4, boolean z2) {
        this.f18804a = i4;
        this.f18805b = z2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18804a) {
            case 0:
                return WebViewAdPlayer.sendFocusChange$lambda$18(this.f18805b);
            case 1:
                return WebViewAdPlayer.sendVisibilityChange$lambda$17(this.f18805b);
            case 2:
                return WebViewAdPlayer.sendMuteChange$lambda$16(this.f18805b);
            default:
                return p.M(Boolean.valueOf(this.f18805b), o0.f26392e);
        }
    }
}
