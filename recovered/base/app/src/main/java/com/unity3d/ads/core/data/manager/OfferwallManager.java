package com.unity3d.ads.core.data.manager;

import ag.c;
import xg.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface OfferwallManager {
    Object getVersion(c cVar);

    Object isAdReady(String str, c cVar);

    Object isConnected(c cVar);

    Object loadAd(String str, c cVar);

    g showAd(String str);
}
