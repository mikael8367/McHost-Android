package pa;

import cf.th;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends x {
    public static final Logger K = Logger.getLogger(c0.class.getName());
    public la.b H;
    public final boolean I;
    public b0 J;

    public c0(la.b bVar, boolean z2) {
        int size = bVar.size();
        this.D = null;
        this.E = size;
        this.H = bVar;
        this.I = z2;
    }

    @Override // pa.r
    public final void d() {
        la.b bVar = this.H;
        this.H = null;
        this.J = null;
        if ((this.f29878a instanceof d) && (bVar != null)) {
            boolean zQ = q();
            com.google.android.gms.internal.play_billing.f0 it = bVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zQ);
            }
        }
    }

    @Override // pa.r
    public final void k() {
        b0 b0Var = this.J;
        if (b0Var != null) {
            b0Var.c();
        }
    }

    @Override // pa.r
    public final String l() {
        la.b bVar = this.H;
        if (bVar == null) {
            return super.l();
        }
        String strValueOf = String.valueOf(bVar);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
        sb2.append("futures=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    public final void r(la.b bVar) {
        int iL = x.F.l(this);
        th.p("Less than 0 remaining futures", iL >= 0);
        if (iL == 0) {
            if (bVar != null) {
                com.google.android.gms.internal.play_billing.f0 it = bVar.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            m0.b(future);
                        } catch (ExecutionException e10) {
                            s(e10.getCause());
                        } catch (Throwable th2) {
                            s(th2);
                        }
                    }
                }
            }
            this.D = null;
            b0 b0Var = this.J;
            if (b0Var != null) {
                try {
                    b0Var.f29822c.execute(b0Var);
                } catch (RejectedExecutionException e11) {
                    b0Var.f29823d.o(e11);
                }
            }
            this.H = null;
        }
    }

    public final void s(Throwable th2) {
        th2.getClass();
        if (this.I && !o(th2)) {
            Set set = this.D;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.f29878a instanceof d)) {
                    Throwable thB = b();
                    Objects.requireNonNull(thB);
                    while (thB != null && setNewSetFromMap.add(thB)) {
                        thB = thB.getCause();
                    }
                }
                x.F.i(this, setNewSetFromMap);
                Set set2 = this.D;
                Objects.requireNonNull(set2);
                set = set2;
            }
            Throwable cause = th2;
            while (true) {
                if (cause == null) {
                    K.log(Level.SEVERE, th2 instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th2);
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
            K.log(Level.SEVERE, z2 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th2);
        }
    }

    public final void t() {
        Objects.requireNonNull(this.H);
        if (this.H.isEmpty()) {
            b0 b0Var = this.J;
            if (b0Var != null) {
                try {
                    b0Var.f29822c.execute(b0Var);
                    return;
                } catch (RejectedExecutionException e10) {
                    b0Var.f29823d.o(e10);
                    return;
                }
            }
            return;
        }
        boolean z2 = this.I;
        d0 d0Var = d0.f29830a;
        if (!z2) {
            androidx.room.z0 z0Var = new androidx.room.z0(29, this, (Object) null);
            com.google.android.gms.internal.play_billing.f0 it = this.H.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).a(z0Var, d0Var);
            }
            return;
        }
        com.google.android.gms.internal.play_billing.f0 it2 = this.H.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            ListenableFuture listenableFuture = (ListenableFuture) it2.next();
            listenableFuture.a(new androidx.room.z0(this, listenableFuture, i4), d0Var);
            i4++;
        }
    }
}
