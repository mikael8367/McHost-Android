package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jd0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0.m f9370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final se0 f9372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ji0 f9373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f9374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qf f9375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a8.a f9376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wt0 f9377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final oi0 f9378i;
    public final tq0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t60 f9379k;

    public jd0(Context context, Executor executor, qf qfVar, a8.a aVar, u0.m mVar, ji0 ji0Var, wt0 wt0Var, se0 se0Var, oi0 oi0Var, tq0 tq0Var, t60 t60Var) {
        this.f9371b = context;
        this.f9374e = executor;
        this.f9375f = qfVar;
        this.f9376g = aVar;
        this.f9370a = mVar;
        this.f9373d = ji0Var;
        this.f9377h = wt0Var;
        this.f9372c = se0Var;
        this.f9378i = oi0Var;
        this.j = tq0Var;
        this.f9379k = t60Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        kd0 kd0Var = new kd0(this);
        synchronized (kd0Var) {
            String str = (String) v7.r.f34166e.f34169c.a(yl.T4);
            qf qfVar = kd0Var.f9788f;
            u0.m mVar = kd0Var.f9784b;
            oi0 oi0Var = kd0Var.f9792k;
            r91 r91VarV = r41.V(r41.M(new c10(kd0Var.f9785c, qfVar, kd0Var.f9789g, mVar, oi0Var, kd0Var.f9793l, kd0Var.f9786d, str, 0), ky.f9968f), new pv(kd0Var, 1), kd0Var.f9787e);
            kd0Var.f9795n = r91VarV;
            s80.p(r91VarV, "NativeJavascriptExecutor.initializeEngine", ky.f9970h);
        }
        return kd0Var;
    }
}
