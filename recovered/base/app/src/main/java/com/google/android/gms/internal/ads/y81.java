package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y81 extends fa1 implements Runnable {
    public static final /* synthetic */ int G = 0;
    public ListenableFuture D;
    public Class E;
    public Object F;

    public y81(ListenableFuture listenableFuture, Class cls, Object obj) {
        listenableFuture.getClass();
        this.D = listenableFuture;
        this.E = cls;
        this.F = obj;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        o(this.D);
        this.D = null;
        this.E = null;
        this.F = null;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        String strJ;
        ListenableFuture listenableFuture = this.D;
        Class cls = this.E;
        Object obj = this.F;
        String strH = super.h();
        if (listenableFuture != null) {
            String string = listenableFuture.toString();
            strJ = a4.a.j(new StringBuilder(string.length() + 16), "inputFuture=[", string, "], ");
        } else {
            strJ = "";
        }
        if (cls == null || obj == null) {
            if (strH != null) {
                return strJ.concat(strH);
            }
            return null;
        }
        int length = strJ.length();
        String string2 = cls.toString();
        int length2 = string2.length();
        String string3 = obj.toString();
        StringBuilder sb2 = new StringBuilder(string3.length() + length + 15 + length2 + 13 + 1);
        a4.a.u(sb2, strJ, "exceptionType=[", string2, "], fallback=[");
        return l.c.n(sb2, string3, "]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objC0;
        ListenableFuture listenableFuture = this.D;
        Class cls = this.E;
        Object obj = this.F;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || (this.f11250a instanceof z81)) {
            return;
        }
        this.D = null;
        try {
            th = listenableFuture instanceof eb1 ? ((eb1) listenableFuture).b() : null;
            objC0 = th == null ? r41.c0(listenableFuture) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 19 + 16);
                a4.a.u(sb2, "Future type ", strValueOf, " threw ", strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th2) {
            th = th2;
        }
        if (th == null) {
            d(objC0);
            return;
        }
        if (!cls.isInstance(th)) {
            n(listenableFuture);
            return;
        }
        try {
            Object objU = u(obj, th);
            this.E = null;
            this.F = null;
            t(objU);
        } catch (Throwable th3) {
            try {
                if (th3 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                f(th3);
            } finally {
                this.E = null;
                this.F = null;
            }
        }
    }

    public abstract void t(Object obj);

    public abstract Object u(Object obj, Throwable th2);
}
