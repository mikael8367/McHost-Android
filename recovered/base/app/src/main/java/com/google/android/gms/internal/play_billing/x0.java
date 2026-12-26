package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.ab1;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y0 f18144a;

    @Override // java.lang.Runnable
    public final void run() {
        w0 w0Var;
        i0 i0Var;
        y0 y0Var = this.f18144a;
        if (y0Var == null || (w0Var = y0Var.D) == null) {
            return;
        }
        this.f18144a = null;
        if (w0Var.isDone()) {
            Object obj = y0Var.f18067a;
            if (obj == null) {
                if (w0Var.isDone()) {
                    if (p0.C.D(y0Var, null, y0.h(w0Var))) {
                        y0.j(y0Var);
                        return;
                    }
                    return;
                }
                h0 h0Var = new h0(y0Var, w0Var);
                if (p0.C.D(y0Var, null, h0Var)) {
                    try {
                        w0Var.e(h0Var, t0.f18096a);
                        return;
                    } catch (Throwable th2) {
                        try {
                            i0Var = new i0(th2);
                        } catch (Error | Exception unused) {
                            i0Var = i0.f18007b;
                        }
                        p0.C.D(y0Var, h0Var, i0Var);
                        return;
                    }
                }
                obj = y0Var.f18067a;
            }
            if (obj instanceof g0) {
                w0Var.cancel(((g0) obj).f18000a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = y0Var.E;
            y0Var.E = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th3) {
                    if (p0.C.D(y0Var, null, new i0(new ab1(str, 1)))) {
                        y0.j(y0Var);
                    }
                    throw th3;
                }
            }
            if (p0.C.D(y0Var, null, new i0(new ab1(str + ": " + w0Var.toString(), 1)))) {
                y0.j(y0Var);
            }
            w0Var.cancel(true);
        } catch (Throwable th4) {
            w0Var.cancel(true);
            throw th4;
        }
    }
}
