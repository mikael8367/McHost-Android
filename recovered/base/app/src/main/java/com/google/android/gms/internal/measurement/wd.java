package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wd implements yd {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f17757d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.j f17758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c1 f17760c;

    public wd(ka.j jVar) {
        c1 c1Var = c1.C;
        this.f17758a = jVar;
        this.f17759b = Math.max(5, 10);
        this.f17760c = c1Var;
    }

    @Override // com.google.android.gms.internal.measurement.yd
    public final void zza() {
        synchronized (wd.class) {
            try {
                if (!f17757d) {
                    rd rdVar = new rd(this, 3);
                    long j = this.f17759b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    pa.s0 s0Var = (pa.s0) this.f17758a.get();
                    com.google.android.gms.internal.ads.u1 u1Var = new com.google.android.gms.internal.ads.u1(this, rdVar, s0Var, j);
                    pa.v0 v0Var = (pa.v0) s0Var;
                    v0Var.getClass();
                    pa.z0 z0Var = new pa.z0(Executors.callable(u1Var, null));
                    pa.t0 t0Var = new pa.t0(z0Var, v0Var.f29886b.schedule(z0Var, j, timeUnit));
                    t0Var.a(new rd(t0Var, 1), pa.d0.f29830a);
                    f17757d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
