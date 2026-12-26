package com.unity3d.ads.adplayer;

import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;
import gf.l2;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18807b;

    public /* synthetic */ g(String str, int i4) {
        this.f18806a = i4;
        this.f18807b = str;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f18806a;
        String str = this.f18807b;
        switch (i4) {
            case 0:
                return WebViewAdPlayer.onBroadcastEvent$lambda$23(str);
            case 1:
                return AndroidUpdateAdQualitySessionToken.invoke$lambda$0(str);
            default:
                Set set = l2.Q1;
                return str;
        }
    }
}
