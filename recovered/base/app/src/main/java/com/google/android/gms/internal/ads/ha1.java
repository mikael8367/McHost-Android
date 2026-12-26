package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ha1 extends ga1 {
    public final ListenableFuture D;

    public ha1(ListenableFuture listenableFuture) {
        listenableFuture.getClass();
        this.D = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.g91, com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        this.D.a(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.g91, java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.D.cancel(z2);
    }

    @Override // com.google.android.gms.internal.ads.g91, java.util.concurrent.Future
    public final Object get() {
        return this.D.get();
    }

    @Override // com.google.android.gms.internal.ads.g91, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.D.isCancelled();
    }

    @Override // com.google.android.gms.internal.ads.g91, java.util.concurrent.Future
    public final boolean isDone() {
        return this.D.isDone();
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String toString() {
        return this.D.toString();
    }

    @Override // com.google.android.gms.internal.ads.g91, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.D.get(j, timeUnit);
    }
}
