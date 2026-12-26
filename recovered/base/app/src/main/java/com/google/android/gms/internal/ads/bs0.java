package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bs0 implements ListenableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListenableFuture f6668c;

    public bs0(ListenableFuture listenableFuture, Object obj, String str) {
        this.f6666a = obj;
        this.f6667b = str;
        this.f6668c = listenableFuture;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        this.f6668c.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.f6668c.cancel(z2);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f6668c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6668c.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6668c.isDone();
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String str = this.f6667b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
        sb2.append(str);
        sb2.append("@");
        sb2.append(iIdentityHashCode);
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f6668c.get(j, timeUnit);
    }
}
