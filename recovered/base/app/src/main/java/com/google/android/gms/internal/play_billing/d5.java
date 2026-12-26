package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d5 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f17973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c5 f17974b = new c5(this);

    public d5(a5 a5Var) {
        this.f17973a = new WeakReference(a5Var);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        a5 a5Var = (a5) this.f17973a.get();
        boolean zCancel = this.f17974b.cancel(z2);
        if (!zCancel || a5Var == null) {
            return zCancel;
        }
        a5Var.f17885a = null;
        a5Var.f17886b = null;
        a5Var.f17887c.i(null);
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.w0
    public final void e(Runnable runnable, Executor executor) {
        this.f17974b.e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f17974b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f17974b.f18172a instanceof k1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f17974b.isDone();
    }

    public final String toString() {
        return this.f17974b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f17974b.get(j, timeUnit);
    }
}
