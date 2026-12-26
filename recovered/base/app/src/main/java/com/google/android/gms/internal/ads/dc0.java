package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7249a;

    public final synchronized boolean a() {
        if (this.f7249a) {
            return false;
        }
        this.f7249a = true;
        notifyAll();
        return true;
    }

    public final synchronized void b() {
        boolean z2 = false;
        while (!this.f7249a) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z2 = true;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean c(long j) {
        if (j > 0) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = j + jElapsedRealtime;
                if (j10 < jElapsedRealtime) {
                    b();
                } else {
                    boolean z2 = false;
                    while (!this.f7249a && jElapsedRealtime < j10) {
                        try {
                            wait(j10 - jElapsedRealtime);
                        } catch (InterruptedException unused) {
                            z2 = true;
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f7249a;
    }
}
