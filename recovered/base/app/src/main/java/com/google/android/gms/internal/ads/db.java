package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class db extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue f7229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cb f7230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sb f7231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f7232d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wy0 f7233e;

    public db(PriorityBlockingQueue priorityBlockingQueue, zu zuVar, sb sbVar, wy0 wy0Var) {
        this.f7229a = priorityBlockingQueue;
        this.f7230b = zuVar;
        this.f7231c = sbVar;
        this.f7233e = wy0Var;
    }

    public final void a() {
        wy0 wy0Var = this.f7233e;
        hb hbVar = (hb) this.f7229a.take();
        SystemClock.elapsedRealtime();
        hbVar.c();
        try {
            try {
                try {
                    hbVar.a("network-queue-take");
                    synchronized (hbVar.f8604e) {
                    }
                    TrafficStats.setThreadStatsTag(hbVar.f8603d);
                    fb fbVarF = this.f7230b.f(hbVar);
                    hbVar.a("network-http-complete");
                    if (fbVarF.f7953e && hbVar.g()) {
                        hbVar.b("not-modified");
                        hbVar.k();
                    } else {
                        com.google.android.gms.common.api.internal.z zVarH = hbVar.h(fbVarF);
                        hbVar.a("network-parse-complete");
                        ya yaVar = (ya) zVarH.f6058c;
                        if (yaVar != null) {
                            this.f7231c.c(hbVar.d(), yaVar);
                            hbVar.a("network-cache-written");
                        }
                        synchronized (hbVar.f8604e) {
                            hbVar.E = true;
                        }
                        wy0Var.i(hbVar, zVarH, null);
                        hbVar.j(zVarH);
                    }
                } catch (kb e10) {
                    SystemClock.elapsedRealtime();
                    wy0Var.getClass();
                    hbVar.a("post-error");
                    ((l0) wy0Var.f14356b).f9994b.post(new s1(1, hbVar, new com.google.android.gms.common.api.internal.z(e10), (Object) null));
                    hbVar.k();
                }
            } catch (Exception e11) {
                Log.e("Volley", nb.d("Unhandled exception %s", e11.toString()), e11);
                kb kbVar = new kb(e11);
                SystemClock.elapsedRealtime();
                wy0Var.getClass();
                hbVar.a("post-error");
                ((l0) wy0Var.f14356b).f9994b.post(new s1(1, hbVar, new com.google.android.gms.common.api.internal.z(kbVar), (Object) null));
                hbVar.k();
            }
            hbVar.c();
        } catch (Throwable th2) {
            hbVar.c();
            throw th2;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f7232d) {
                    Thread.currentThread().interrupt();
                    return;
                }
                nb.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
