package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s91 extends fa1 implements Runnable {
    public static final /* synthetic */ int F = 0;
    public ListenableFuture D;
    public Object E;

    public s91(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.D = listenableFuture;
        this.E = obj;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        o(this.D);
        this.D = null;
        this.E = null;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        String strJ;
        ListenableFuture listenableFuture = this.D;
        Object obj = this.E;
        String strH = super.h();
        if (listenableFuture != null) {
            String string = listenableFuture.toString();
            strJ = a4.a.j(new StringBuilder(string.length() + 16), "inputFuture=[", string, "], ");
        } else {
            strJ = "";
        }
        if (obj == null) {
            if (strH != null) {
                return strJ.concat(strH);
            }
            return null;
        }
        int length = strJ.length();
        String string2 = obj.toString();
        return s.f0.q(new StringBuilder(string2.length() + length + 10 + 1), strJ, "function=[", string2, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.D;
        Object obj = this.E;
        if (((this.f11250a instanceof z81) | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.D = null;
        if (listenableFuture.isCancelled()) {
            n(listenableFuture);
            return;
        }
        try {
            try {
                Object objU = u(obj, r41.c0(listenableFuture));
                this.E = null;
                t(objU);
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    f(th2);
                } finally {
                    this.E = null;
                }
            }
        } catch (Error e10) {
            f(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            f(e11.getCause());
        } catch (Exception e12) {
            f(e12);
        }
    }

    public abstract void t(Object obj);

    public abstract Object u(Object obj, Object obj2);
}
