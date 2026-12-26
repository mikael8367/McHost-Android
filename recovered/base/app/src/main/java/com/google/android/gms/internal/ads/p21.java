package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p21 implements n21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jx0 f11503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f31 f11504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l31 f11505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a41 f11506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f11507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f11508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f11509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f11510h = new AtomicReference("2.960507516.-1");

    public p21(jx0 jx0Var, f31 f31Var, l31 l31Var, a41 a41Var, ExecutorService executorService, bz0 bz0Var) {
        this.f11503a = jx0Var;
        this.f11504b = f31Var;
        this.f11505c = l31Var;
        this.f11506d = a41Var;
        this.f11507e = executorService;
        boolean zN0 = bz0Var.n0();
        this.f11509g = zN0;
        this.f11508f = zN0 ? new ya1(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 a(Context context, View view, Activity activity) {
        return r41.F(this.f11507e, new mc0(this, context, view, activity, 3));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 b(Context context) {
        return r41.F(this.f11507e, new a6.u(13, this, context, false));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final void c(InputEvent inputEvent) {
        hx0 hx0VarB = this.f11503a.b();
        a41 a41Var = this.f11506d;
        if (hx0VarB == null) {
            a41Var.b(15004);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.f11509g) {
                this.f11508f.execute(new s1(10, this, hx0VarB, MotionEvent.obtain((MotionEvent) inputEvent)));
            } else {
                try {
                    hx0VarB.g((MotionEvent) inputEvent);
                } catch (ix0 e10) {
                    a41Var.d(15005, e10);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 d(Context context, String str, View view) {
        return r41.F(this.f11508f, new mc0(this, context, str, view, 4));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final String zza() {
        return (String) this.f11510h.get();
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final ga1 zzb() {
        ga1 ga1VarS = ga1.s(this.f11504b.zzb());
        f21 f21Var = f21.f7836e;
        da1 da1Var = da1.f7227a;
        final int i4 = 0;
        q91 q91VarT = r41.T(r41.V(r41.N(ga1VarS, Throwable.class, f21Var, da1Var), new y41(this) { // from class: com.google.android.gms.internal.ads.o21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p21 f11139b;

            {
                this.f11139b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                switch (i4) {
                    case 0:
                        h01 h01Var = (h01) obj;
                        p21 p21Var = this.f11139b;
                        if (p21Var.f11505c.a(h01Var) && h01Var != null) {
                            return new Boolean(true);
                        }
                        p21Var.f11506d.b(15003);
                        throw new bb.m(1);
                    default:
                        ex0 ex0Var = (ex0) obj;
                        if (ex0Var == null) {
                            throw new bb.m(3);
                        }
                        File file = ex0Var.f7758b;
                        if (Build.VERSION.SDK_INT >= 34) {
                            file.setReadOnly();
                        }
                        p21 p21Var2 = this.f11139b;
                        p21Var2.f11506d.f(15002, new yo0(7, p21Var2, ex0Var));
                        return new Boolean(true);
                }
            }
        }, da1Var), new mq(this, 15), da1Var);
        final int i10 = 1;
        return r41.V(r41.V(q91VarT, new y41(this) { // from class: com.google.android.gms.internal.ads.o21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p21 f11139b;

            {
                this.f11139b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                switch (i10) {
                    case 0:
                        h01 h01Var = (h01) obj;
                        p21 p21Var = this.f11139b;
                        if (p21Var.f11505c.a(h01Var) && h01Var != null) {
                            return new Boolean(true);
                        }
                        p21Var.f11506d.b(15003);
                        throw new bb.m(1);
                    default:
                        ex0 ex0Var = (ex0) obj;
                        if (ex0Var == null) {
                            throw new bb.m(3);
                        }
                        File file = ex0Var.f7758b;
                        if (Build.VERSION.SDK_INT >= 34) {
                            file.setReadOnly();
                        }
                        p21 p21Var2 = this.f11139b;
                        p21Var2.f11506d.f(15002, new yo0(7, p21Var2, ex0Var));
                        return new Boolean(true);
                }
            }
        }, da1Var), f21.f7835d, da1Var);
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final int zzg() {
        return 3;
    }
}
