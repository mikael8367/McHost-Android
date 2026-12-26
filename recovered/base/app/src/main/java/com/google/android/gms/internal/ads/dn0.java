package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListenableFuture f7337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b9.a f7339c;

    public dn0(ListenableFuture listenableFuture, long j, b9.a aVar) {
        this.f7337a = listenableFuture;
        this.f7339c = aVar;
        aVar.getClass();
        this.f7338b = SystemClock.elapsedRealtime() + j;
    }
}
