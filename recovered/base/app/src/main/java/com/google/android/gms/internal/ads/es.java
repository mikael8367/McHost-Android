package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class es {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qr f7707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListenableFuture f7708b;

    public es(qr qrVar) {
        this.f7707a = qrVar;
    }

    public final void a() {
        if (this.f7708b == null) {
            my myVar = new my();
            this.f7708b = myVar;
            this.f7707a.b().p(new ds(myVar), new as(myVar));
        }
    }
}
