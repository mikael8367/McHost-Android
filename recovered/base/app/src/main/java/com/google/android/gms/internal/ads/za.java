package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class za extends Thread {
    public static final boolean C = nb.f10833a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue f15608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue f15609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sb f15610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f15611d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hx f15612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final wy0 f15613f;

    public za(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, sb sbVar, wy0 wy0Var) {
        this.f15608a = priorityBlockingQueue;
        this.f15609b = priorityBlockingQueue2;
        this.f15610c = sbVar;
        this.f15613f = wy0Var;
        this.f15612e = new hx(this, priorityBlockingQueue2, wy0Var);
    }

    public final void a() {
        hb hbVar = (hb) this.f15608a.take();
        hbVar.a("cache-queue-take");
        hbVar.c();
        try {
            synchronized (hbVar.f8604e) {
            }
            sb sbVar = this.f15610c;
            ya yaVarB = sbVar.b(hbVar.d());
            if (yaVarB == null) {
                hbVar.a("cache-miss");
                if (!this.f15612e.p(hbVar)) {
                    this.f15609b.put(hbVar);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (yaVarB.f14808e < jCurrentTimeMillis) {
                    hbVar.a("cache-hit-expired");
                    hbVar.F = yaVarB;
                    if (!this.f15612e.p(hbVar)) {
                        this.f15609b.put(hbVar);
                    }
                } else {
                    hbVar.a("cache-hit");
                    com.google.android.gms.common.api.internal.z zVarH = hbVar.h(new fb(200, yaVarB.f14804a, yaVarB.f14810g, false));
                    hbVar.a("cache-hit-parsed");
                    if (!(((kb) zVarH.f6059d) == null)) {
                        hbVar.a("cache-parsing-failed");
                        String strD = hbVar.d();
                        synchronized (sbVar) {
                            ya yaVarB2 = sbVar.b(strD);
                            if (yaVarB2 != null) {
                                yaVarB2.f14809f = 0L;
                                yaVarB2.f14808e = 0L;
                                sbVar.c(strD, yaVarB2);
                            }
                        }
                        hbVar.F = null;
                        if (!this.f15612e.p(hbVar)) {
                            this.f15609b.put(hbVar);
                        }
                    } else if (yaVarB.f14809f < jCurrentTimeMillis) {
                        hbVar.a("cache-hit-refresh-needed");
                        hbVar.F = yaVarB;
                        zVarH.f6056a = true;
                        if (this.f15612e.p(hbVar)) {
                            this.f15613f.i(hbVar, zVarH, null);
                        } else {
                            this.f15613f.i(hbVar, zVarH, new pa.k0(6, this, hbVar, false));
                        }
                    } else {
                        this.f15613f.i(hbVar, zVarH, null);
                    }
                }
            }
            hbVar.c();
        } catch (Throwable th2) {
            hbVar.c();
            throw th2;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (C) {
            nb.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f15610c.d();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f15611d) {
                    Thread.currentThread().interrupt();
                    return;
                }
                nb.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
