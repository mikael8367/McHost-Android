package com.google.android.gms.internal.play_billing;

import cf.jg;
import com.android.billingclient.api.BillingResult;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f18102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u8.m f18103b;

    public u0(w0 w0Var, u8.m mVar) {
        this.f18102a = w0Var;
        this.f18103b = mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thB;
        w0 w0Var = this.f18102a;
        boolean z2 = w0Var instanceof z0;
        u8.m mVar = this.f18103b;
        if (z2 && (thB = ((z0) w0Var).b()) != null) {
            mVar.q(thB);
            return;
        }
        try {
            if (!w0Var.isDone()) {
                throw new IllegalStateException(jg.F("Future was expected to be done: %s", w0Var));
            }
            boolean z8 = false;
            Future future = w0Var;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z8 = true;
                    future = future;
                } catch (Throwable th2) {
                    if (z8) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            Integer num = (Integer) obj;
            int iIntValue = num.intValue();
            com.android.billingclient.api.l lVar = (com.android.billingclient.api.l) mVar.f33377e;
            if (iIntValue <= 0) {
                ((Runnable) mVar.f33376d).run();
                return;
            }
            int i4 = mVar.f33374b;
            int iIntValue2 = num.intValue();
            lVar.getClass();
            BillingResult billingResultA = com.android.billingclient.api.m.a(iIntValue2, "Billing override value was set by a license tester.");
            lVar.T(i4, billingResultA, c4.LICENSE_TESTER_BILLING_OVERRIDE);
            ((d3.a) mVar.f33375c).accept(billingResultA);
        } catch (ExecutionException e10) {
            mVar.q(e10.getCause());
        } catch (Throwable th3) {
            mVar.q(th3);
        }
    }

    public final String toString() {
        ze.f fVar = new ze.f(u0.class.getSimpleName());
        p pVar = new p();
        ((p) fVar.f37298d).f18063b = pVar;
        fVar.f37298d = pVar;
        pVar.f18062a = this.f18103b;
        return fVar.toString();
    }
}
