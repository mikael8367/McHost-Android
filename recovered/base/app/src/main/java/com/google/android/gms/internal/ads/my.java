package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class my implements ListenableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final za1 f10714a = new za1();

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        this.f10714a.a(runnable, executor);
    }

    public final boolean b(Object obj) {
        boolean zD = this.f10714a.d(obj);
        if (!zD) {
            u7.k.C.f33314h.e("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return zD;
    }

    public final void c(Throwable th2) {
        if (this.f10714a.f(th2)) {
            return;
        }
        u7.k.C.f33314h.e("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        return this.f10714a.cancel(z2);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f10714a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10714a.f11250a instanceof z81;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f10714a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f10714a.get(j, timeUnit);
    }
}
