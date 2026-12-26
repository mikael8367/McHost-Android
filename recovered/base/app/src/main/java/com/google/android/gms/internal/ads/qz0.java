package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qz0 implements oz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f12197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PriorityQueue f12198b = new PriorityQueue();

    public qz0(Executor executor) {
        this.f12197a = executor;
    }

    @Override // com.google.android.gms.internal.ads.oz0
    public final void a(Runnable runnable, long j) {
        if (j <= 0) {
            this.f12197a.execute(runnable);
            return;
        }
        rz0 rz0Var = new rz0(runnable, SystemClock.elapsedRealtime() + j);
        PriorityQueue priorityQueue = this.f12198b;
        synchronized (priorityQueue) {
            priorityQueue.add(rz0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.oz0
    public final void zzb() {
        PriorityQueue priorityQueue = this.f12198b;
        synchronized (priorityQueue) {
            try {
                if (priorityQueue.isEmpty()) {
                    return;
                }
                PriorityQueue priorityQueue2 = new PriorityQueue();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                for (rz0 rz0Var = (rz0) priorityQueue.peek(); rz0Var != null && rz0Var.f12574b <= jElapsedRealtime; rz0Var = (rz0) priorityQueue.peek()) {
                    priorityQueue2.add(rz0Var);
                }
                Iterator it = priorityQueue2.iterator();
                while (it.hasNext()) {
                    try {
                        this.f12197a.execute(((rz0) it.next()).f12573a);
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
