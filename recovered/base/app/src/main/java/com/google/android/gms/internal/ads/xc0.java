package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rq0 f14509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f14510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yd0 f14511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nd0 f14512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final se0 f14514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wt0 f14515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ji0 f14516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t60 f14517i;
    public final qe0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final df0 f14518k;

    public xc0(rq0 rq0Var, Executor executor, yd0 yd0Var, Context context, se0 se0Var, wt0 wt0Var, ji0 ji0Var, nd0 nd0Var, qe0 qe0Var, df0 df0Var, t60 t60Var) {
        this.f14509a = rq0Var;
        this.f14510b = executor;
        this.f14511c = yd0Var;
        this.f14513e = context;
        this.f14514f = se0Var;
        this.f14515g = wt0Var;
        this.f14516h = ji0Var;
        this.f14512d = nd0Var;
        this.j = qe0Var;
        this.f14518k = df0Var;
        this.f14517i = t60Var;
    }

    public static final void b(u00 u00Var) {
        u00Var.C0("/videoClicked", sp.f12875d);
        o10 o10VarP = u00Var.P();
        synchronized (o10VarP.f11100d) {
            o10VarP.N = true;
        }
        u00Var.C0("/getNativeAdViewSignals", sp.f12884n);
        u00Var.C0("/getNativeClickMeta", sp.f12885o);
    }

    public final void a(u00 u00Var, u7.a aVar, bx bxVar) {
        df0 df0Var;
        b(u00Var);
        u00Var.C0("/video", sp.f12878g);
        u00Var.C0("/videoMeta", sp.f12879h);
        u00Var.C0("/precache", new np(26));
        u00Var.C0("/delayPageLoaded", sp.f12881k);
        u00Var.C0("/instrument", sp.f12880i);
        u00Var.C0("/log", sp.f12874c);
        u00Var.C0("/click", new qp(0, null, null));
        if (this.f14509a.f12488b != null) {
            o10 o10VarP = u00Var.P();
            synchronized (o10VarP.f11100d) {
                o10VarP.P = true;
            }
            u00Var.C0("/open", new bq(true != ((Boolean) v7.r.f34166e.f34169c.a(yl.Jf)).booleanValue() ? null : aVar, null, null, null, null, null, this.f14517i));
        } else {
            o10 o10VarP2 = u00Var.P();
            synchronized (o10VarP2.f11100d) {
                o10VarP2.P = false;
            }
        }
        if (u7.k.C.f33330y.a(u00Var.getContext())) {
            HashMap map = new HashMap();
            if (u00Var.q() != null) {
                map = u00Var.q().f8771w0;
            }
            u00Var.C0("/logScionEvent", new qp(1, u00Var.getContext(), map));
        }
        ul ulVar = yl.Jf;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            u00Var.P().S = aVar;
            u00Var.P().U = bxVar;
        }
        if (!((Boolean) rVar.f34169c.a(yl.X8)).booleanValue() || (df0Var = this.f14518k) == null) {
            return;
        }
        u00Var.C0("/onDeviceStorageEvent", new jp(df0Var, 3));
    }
}
