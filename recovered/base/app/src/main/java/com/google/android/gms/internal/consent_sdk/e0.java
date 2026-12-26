package com.google.android.gms.internal.consent_sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f15926b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f15925a = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f15927c = new WeakReference(null);

    public e0() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.google.android.gms.internal.consent_sdk.d0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                e0 e0Var = this.f15916a;
                Thread thread = new Thread(runnable, l.c.e(e0Var.f15925a.getAndIncrement(), "Google consent worker #"));
                e0Var.f15927c = new WeakReference(thread);
                return thread;
            }
        });
        this.f15926b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Thread.currentThread() == this.f15927c.get()) {
            runnable.run();
        } else {
            this.f15926b.execute(runnable);
        }
    }
}
