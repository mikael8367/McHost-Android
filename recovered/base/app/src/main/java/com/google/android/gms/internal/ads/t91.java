package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t91 extends w91 {
    public static final qa1 K = new qa1(t91.class, 0);
    public q61 H;
    public final boolean I;
    public final boolean J;

    public t91(q61 q61Var, boolean z2, boolean z8) {
        int size = q61Var.size();
        this.D = null;
        this.E = size;
        this.H = q61Var;
        this.I = z2;
        this.J = z8;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        q61 q61Var = this.H;
        s(1);
        if ((q61Var != null) && (this.f11250a instanceof z81)) {
            boolean zM = m();
            e81 e81VarA = q61Var.a();
            while (e81VarA.hasNext()) {
                ((ListenableFuture) e81VarA.next()).cancel(zM);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        q61 q61Var = this.H;
        return q61Var != null ? "futures=".concat(q61Var.toString()) : super.h();
    }

    public abstract void s(int i4);

    public final void t(int i4, ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.H = null;
                cancel(false);
            } else {
                try {
                    x(i4, bp1.l(listenableFuture));
                } catch (ExecutionException e10) {
                    u(e10.getCause());
                } catch (Throwable th2) {
                    u(th2);
                }
            }
            v(null);
        } catch (Throwable th3) {
            v(null);
            throw th3;
        }
    }

    public final void u(Throwable th2) {
        th2.getClass();
        if (this.I && !f(th2)) {
            Set set = this.D;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.f11250a instanceof z81)) {
                    Throwable thB = b();
                    Objects.requireNonNull(thB);
                    while (thB != null && setNewSetFromMap.add(thB)) {
                        thB = thB.getCause();
                    }
                }
                w91.F.g(this, setNewSetFromMap);
                Set set2 = this.D;
                Objects.requireNonNull(set2);
                set = set2;
            }
            Throwable cause = th2;
            while (true) {
                if (cause == null) {
                    K.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th2 instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th2);
                    return;
                } else if (!set.add(cause)) {
                    break;
                } else {
                    cause = cause.getCause();
                }
            }
        }
        boolean z2 = th2 instanceof Error;
        if (z2) {
            K.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != z2 ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th2);
        }
    }

    public final void v(q61 q61Var) {
        int iR = w91.F.r(this);
        int i4 = 0;
        iz.P("Less than 0 remaining futures", iR >= 0);
        if (iR == 0) {
            if (q61Var != null) {
                e81 e81VarA = q61Var.a();
                while (e81VarA.hasNext()) {
                    ListenableFuture listenableFuture = (ListenableFuture) e81VarA.next();
                    if (!listenableFuture.isCancelled()) {
                        try {
                            x(i4, bp1.l(listenableFuture));
                        } catch (ExecutionException e10) {
                            u(e10.getCause());
                        } catch (Throwable th2) {
                            u(th2);
                        }
                    }
                    i4++;
                }
            }
            this.D = null;
            y();
            s(2);
        }
    }

    public final void w() {
        Objects.requireNonNull(this.H);
        if (this.H.isEmpty()) {
            y();
            return;
        }
        boolean z2 = this.I;
        da1 da1Var = da1.f7227a;
        if (z2) {
            e81 e81VarA = this.H.a();
            int i4 = 0;
            while (e81VarA.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) e81VarA.next();
                int i10 = i4 + 1;
                if (listenableFuture.isDone()) {
                    t(i4, listenableFuture);
                } else {
                    listenableFuture.a(new eg0(this, i4, 1, listenableFuture), da1Var);
                }
                i4 = i10;
            }
            return;
        }
        q61 q61Var = this.H;
        q61 q61Var2 = true != this.J ? null : q61Var;
        yo0 yo0Var = new yo0(10, this, q61Var2);
        e81 e81VarA2 = q61Var.a();
        while (e81VarA2.hasNext()) {
            ListenableFuture listenableFuture2 = (ListenableFuture) e81VarA2.next();
            if (listenableFuture2.isDone()) {
                v(q61Var2);
            } else {
                listenableFuture2.a(yo0Var, da1Var);
            }
        }
    }

    public abstract void x(int i4, Object obj);

    public abstract void y();
}
