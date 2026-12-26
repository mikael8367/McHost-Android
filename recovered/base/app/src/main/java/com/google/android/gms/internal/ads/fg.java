package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fg implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7999a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f8000b = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f8001c = new AtomicInteger(1);

    public fg() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f7999a) {
            case 0:
                Thread threadNewThread = this.f8000b.newThread(runnable);
                int andIncrement = this.f8001c.getAndIncrement();
                StringBuilder sb2 = new StringBuilder(String.valueOf(andIncrement).length() + 5);
                sb2.append("gads-");
                sb2.append(andIncrement);
                threadNewThread.setName(sb2.toString());
                return threadNewThread;
            default:
                Thread threadNewThread2 = this.f8000b.newThread(runnable);
                threadNewThread2.setName("PlayBillingLibrary-" + this.f8001c.getAndIncrement());
                return threadNewThread2;
        }
    }

    public fg(com.android.billingclient.api.a aVar) {
    }
}
