package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tr0 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13305b;

    public /* synthetic */ tr0(String str) {
        this.f13304a = 0;
        this.f13305b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i4 = this.f13304a;
        Object obj = this.f13305b;
        switch (i4) {
            case 0:
                String str = zr0.f15760a;
                return new Thread(runnable, (String) obj);
            default:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(runnable);
                if (threadNewThread == null) {
                    throw new NullPointerException("Default ThreadFactory returned null thread");
                }
                threadNewThread.setName("punch".concat(String.valueOf(threadNewThread.getName())));
                return threadNewThread;
        }
    }

    public /* synthetic */ tr0() {
        this.f13304a = 1;
        this.f13305b = Executors.defaultThreadFactory();
    }
}
