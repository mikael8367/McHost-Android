package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fk0 extends ek0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q20 f8033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d70 f8034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g90 f8035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk0 f8036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final aj0 f8037e;

    public fk0(q20 q20Var, d70 d70Var, g90 g90Var, jk0 jk0Var, aj0 aj0Var) {
        this.f8033a = q20Var;
        this.f8034b = d70Var;
        this.f8035c = g90Var;
        this.f8036d = jk0Var;
        this.f8037e = aj0Var;
    }

    @Override // com.google.android.gms.internal.ads.ek0
    public final bs0 c(rq0 rq0Var, Bundle bundle, hq0 hq0Var, nq0 nq0Var) {
        d70 d70Var = this.f8034b;
        d70Var.f7173b = rq0Var;
        d70Var.f7174c = bundle;
        d70Var.f7176e = new zq0(13, nq0Var, hq0Var, this.f8036d);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.K4)).booleanValue()) {
            d70Var.f7177f = this.f8037e;
        }
        q20 q20Var = this.f8033a.f11837b;
        d70 d70Var2 = new d70(d70Var);
        g90 g90Var = this.f8035c;
        nn1.d(g90Var, g90.class);
        c60 c60VarZza = new t20(q20Var, new o90(15), g90Var, d70Var2, new wy0(29), null, null).zza();
        return c60VarZza.c(c60VarZza.b());
    }
}
