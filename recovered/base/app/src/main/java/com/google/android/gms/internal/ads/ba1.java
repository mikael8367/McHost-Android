package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ba1 extends pa1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f6526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ca1 f6527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable f6528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ca1 f6529f;

    public ba1(ca1 ca1Var, Callable callable, Executor executor) {
        this.f6529f = ca1Var;
        this.f6527d = ca1Var;
        executor.getClass();
        this.f6526c = executor;
        this.f6528e = callable;
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final Object a() {
        return this.f6528e.call();
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final String c() {
        return this.f6528e.toString();
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final boolean d() {
        return this.f6527d.isDone();
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final void e(Object obj) {
        this.f6527d.L = null;
        this.f6529f.d(obj);
    }

    @Override // com.google.android.gms.internal.ads.pa1
    public final void f(Throwable th2) {
        ca1 ca1Var = this.f6527d;
        ca1Var.L = null;
        if (th2 instanceof ExecutionException) {
            ca1Var.f(((ExecutionException) th2).getCause());
        } else if (th2 instanceof CancellationException) {
            ca1Var.cancel(false);
        } else {
            ca1Var.f(th2);
        }
    }
}
