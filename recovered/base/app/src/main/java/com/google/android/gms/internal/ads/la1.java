package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class la1 extends f91 implements Runnable {
    public ListenableFuture D;

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        this.D = null;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        ListenableFuture listenableFuture = this.D;
        if (listenableFuture == null) {
            return null;
        }
        String string = listenableFuture.toString();
        return a4.a.j(new StringBuilder(string.length() + 11), "delegate=[", string, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.D;
        if (listenableFuture != null) {
            n(listenableFuture);
        }
    }
}
