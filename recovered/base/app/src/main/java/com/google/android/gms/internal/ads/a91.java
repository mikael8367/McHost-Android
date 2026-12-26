package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a91 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g91 f6190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListenableFuture f6191b;

    public a91(g91 g91Var, ListenableFuture listenableFuture) {
        this.f6190a = g91Var;
        this.f6191b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6190a.f11250a != this) {
            return;
        }
        ListenableFuture listenableFuture = this.f6191b;
        if (o91.C.b0(this.f6190a, this, g91.i(listenableFuture))) {
            g91.p(this.f6190a, false);
        }
    }
}
