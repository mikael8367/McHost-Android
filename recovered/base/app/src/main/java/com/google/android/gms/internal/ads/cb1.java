package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cb1 extends pa1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6845c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ db1 f6846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6847e;

    public cb1(db1 db1Var, x91 x91Var) {
        this.f6846d = db1Var;
        this.f6847e = x91Var;
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final Object a() {
        switch (this.f6845c) {
            case 0:
                x91 x91Var = (x91) this.f6847e;
                ListenableFuture listenableFutureZza = x91Var.zza();
                if (listenableFutureZza != null) {
                    return listenableFutureZza;
                }
                throw new NullPointerException(s80.L("AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", x91Var));
            default:
                return ((Callable) this.f6847e).call();
        }
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final String c() {
        switch (this.f6845c) {
            case 0:
                return ((x91) this.f6847e).toString();
            default:
                return ((Callable) this.f6847e).toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final boolean d() {
        switch (this.f6845c) {
            case 0:
                break;
        }
        return this.f6846d.isDone();
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final void e(Object obj) {
        switch (this.f6845c) {
            case 0:
                this.f6846d.n((ListenableFuture) obj);
                break;
            default:
                this.f6846d.d(obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final void f(Throwable th2) {
        switch (this.f6845c) {
            case 0:
                this.f6846d.f(th2);
                break;
            default:
                this.f6846d.f(th2);
                break;
        }
    }

    public cb1(db1 db1Var, Callable callable) {
        this.f6846d = db1Var;
        callable.getClass();
        this.f6847e = callable;
    }
}
