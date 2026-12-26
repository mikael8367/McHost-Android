package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gk0 extends ek0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q20 f8305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d70 f8306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dl0 f8307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g90 f8308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oa0 f8309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o80 f8310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f8311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a90 f8312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jk0 f8313i;
    public final aj0 j;

    public gk0(q20 q20Var, d70 d70Var, dl0 dl0Var, g90 g90Var, oa0 oa0Var, o80 o80Var, ViewGroup viewGroup, a90 a90Var, jk0 jk0Var, aj0 aj0Var) {
        this.f8305a = q20Var;
        this.f8306b = d70Var;
        this.f8307c = dl0Var;
        this.f8308d = g90Var;
        this.f8309e = oa0Var;
        this.f8310f = o80Var;
        this.f8311g = viewGroup;
        this.f8312h = a90Var;
        this.f8313i = jk0Var;
        this.j = aj0Var;
    }

    @Override // com.google.android.gms.internal.ads.ek0
    public final bs0 c(rq0 rq0Var, Bundle bundle, hq0 hq0Var, nq0 nq0Var) {
        d70 d70Var = this.f8306b;
        d70Var.f7173b = rq0Var;
        d70Var.f7174c = bundle;
        d70Var.f7176e = new zq0(13, nq0Var, hq0Var, this.f8313i);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.K4)).booleanValue()) {
            d70Var.f7177f = this.j;
        }
        q20 q20Var = this.f8305a.f11837b;
        d70 d70Var2 = new d70(d70Var);
        zu zuVar = new zu(this.f8310f, this.f8312h);
        ry0 ry0Var = new ry0(this.f8311g, 14);
        g90 g90Var = this.f8308d;
        nn1.d(g90Var, g90.class);
        dl0 dl0Var = this.f8307c;
        nn1.d(dl0Var, dl0.class);
        wy0 wy0Var = new wy0(29);
        oa0 oa0Var = this.f8309e;
        nn1.d(oa0Var, oa0.class);
        c60 c60Var = (c60) new v20(q20Var, ry0Var, oa0Var, new o90(15), g90Var, d70Var2, wy0Var, dl0Var, zuVar, null, null).f13773t.zzb();
        return c60Var.c(c60Var.b());
    }
}
