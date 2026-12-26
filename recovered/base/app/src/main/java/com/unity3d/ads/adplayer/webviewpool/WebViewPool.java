package com.unity3d.ads.adplayer.webviewpool;

import ag.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface WebViewPool {
    Object acquireForShow(c cVar);

    Object acquireFreshEntry(c cVar);

    Object enqueueRecycled(PoolEntry poolEntry, c cVar);

    Object initialize(int i4, c cVar);

    Object release(PoolEntry poolEntry, c cVar);

    Object resetEntry(PoolEntry poolEntry, c cVar);
}
