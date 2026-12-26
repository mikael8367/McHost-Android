package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i11 implements s11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f8874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zd f8875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a41 f8876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z31 f8877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8878e;

    public i11(zd zdVar, Map map, bz0 bz0Var, a41 a41Var) {
        this.f8874a = map;
        this.f8875b = zdVar;
        this.f8876c = a41Var;
        this.f8877d = a41Var.a(112);
        this.f8878e = bz0Var.b0();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z31 z31Var;
        ne neVar;
        try {
            try {
                try {
                    try {
                        try {
                            this.f8877d.a();
                            ListenableFuture listenableFuture = (ListenableFuture) this.f8874a.get("gs");
                            if (listenableFuture != null && (neVar = (ne) listenableFuture.get(this.f8878e, TimeUnit.MILLISECONDS)) != null) {
                                zd zdVar = this.f8875b;
                                synchronized (zdVar) {
                                    try {
                                        xe xeVarF0 = neVar.F0();
                                        zdVar.c();
                                        ((ne) zdVar.f6964b).w0(xeVarF0);
                                        long jC0 = neVar.C0();
                                        zdVar.c();
                                        ((ne) zdVar.f6964b).c0(jC0);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            z31Var = this.f8877d;
                        } catch (ClassCastException e10) {
                            z31 z31Var2 = this.f8877d;
                            z31Var2.b(e10);
                            z31Var2.c();
                            return null;
                        }
                    } catch (TimeoutException unused) {
                        this.f8876c.b(127);
                        z31Var = this.f8877d;
                    }
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                    z31Var = this.f8877d;
                }
                z31Var.c();
                return null;
            } catch (ExecutionException e11) {
                e = e11;
                Throwable cause = e.getCause();
                z31 z31Var3 = this.f8877d;
                if (cause != null) {
                    e = cause;
                }
                z31Var3.b(e);
                z31Var3.c();
                return null;
            }
        } catch (Throwable th3) {
            this.f8877d.c();
            throw th3;
        }
    }
}
