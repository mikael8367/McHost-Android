package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga1 extends g91 {
    public static ga1 s(ListenableFuture listenableFuture) {
        return listenableFuture instanceof ga1 ? (ga1) listenableFuture : new ha1(listenableFuture);
    }
}
