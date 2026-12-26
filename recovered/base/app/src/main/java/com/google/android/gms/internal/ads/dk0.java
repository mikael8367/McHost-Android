package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dk0 extends ek0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7304a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q20 f7305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d70 f7306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g90 f7307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk0 f7308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aj0 f7309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7310g;

    public dk0(q20 q20Var, d70 d70Var, g90 g90Var, oq0 oq0Var, jk0 jk0Var, aj0 aj0Var) {
        this.f7305b = q20Var;
        this.f7306c = d70Var;
        this.f7307d = g90Var;
        this.f7310g = oq0Var;
        this.f7308e = jk0Var;
        this.f7309f = aj0Var;
    }

    @Override // com.google.android.gms.internal.ads.ek0
    public final bs0 c(rq0 rq0Var, Bundle bundle, hq0 hq0Var, nq0 nq0Var) {
        oq0 oq0Var;
        switch (this.f7304a) {
            case 0:
                d70 d70Var = this.f7306c;
                d70Var.f7173b = rq0Var;
                d70Var.f7174c = bundle;
                d70Var.f7176e = new zq0(13, nq0Var, hq0Var, this.f7308e);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.K4)).booleanValue()) {
                    d70Var.f7177f = this.f7309f;
                }
                q20 q20Var = this.f7305b.f11837b;
                d70 d70Var2 = new d70(d70Var);
                oa0 oa0Var = (oa0) this.f7310g;
                ry0 ry0Var = new ry0((Object) null, 14);
                g90 g90Var = this.f7307d;
                nn1.d(g90Var, g90.class);
                nn1.d(oa0Var, oa0.class);
                c60 c60Var = (c60) new o20(q20Var, ry0Var, oa0Var, new o90(15), g90Var, d70Var2, new wy0(29), null, null).f11127p.zzb();
                return c60Var.c(c60Var.b());
            case 1:
                d70 d70Var3 = this.f7306c;
                d70Var3.f7173b = rq0Var;
                d70Var3.f7174c = bundle;
                d70Var3.f7176e = new zq0(13, nq0Var, hq0Var, this.f7308e);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.K4)).booleanValue()) {
                    d70Var3.f7177f = this.f7309f;
                }
                q20 q20Var2 = this.f7305b.f11837b;
                d70 d70Var4 = new d70(d70Var3);
                dl0 dl0Var = (dl0) this.f7310g;
                g90 g90Var2 = this.f7307d;
                nn1.d(g90Var2, g90.class);
                nn1.d(dl0Var, dl0.class);
                c60 c60Var2 = (c60) new y20(q20Var2, new o90(15), g90Var2, d70Var4, new wy0(29), dl0Var, null, null).f14734o.zzb();
                return c60Var2.c(c60Var2.b());
            default:
                d70 d70Var5 = this.f7306c;
                d70Var5.f7173b = rq0Var;
                d70Var5.f7174c = bundle;
                d70Var5.f7176e = new zq0(13, nq0Var, hq0Var, this.f7308e);
                ul ulVar = yl.J4;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (oq0Var = (oq0) this.f7310g) != null) {
                    d70Var5.f7175d = oq0Var;
                }
                if (((Boolean) rVar.f34169c.a(yl.K4)).booleanValue()) {
                    d70Var5.f7177f = this.f7309f;
                }
                q20 q20Var3 = this.f7305b.f11837b;
                d70 d70Var6 = new d70(d70Var5);
                g90 g90Var3 = this.f7307d;
                nn1.d(g90Var3, g90.class);
                c60 c60VarZza = new b30(q20Var3, new o90(15), g90Var3, d70Var6, new wy0(29), null, null).zza();
                return c60VarZza.c(c60VarZza.b());
        }
    }

    public dk0(q20 q20Var, d70 d70Var, dl0 dl0Var, g90 g90Var, jk0 jk0Var, aj0 aj0Var) {
        this.f7305b = q20Var;
        this.f7306c = d70Var;
        this.f7310g = dl0Var;
        this.f7307d = g90Var;
        this.f7308e = jk0Var;
        this.f7309f = aj0Var;
    }

    public dk0(q20 q20Var, oa0 oa0Var, d70 d70Var, g90 g90Var, jk0 jk0Var, aj0 aj0Var) {
        this.f7305b = q20Var;
        this.f7310g = oa0Var;
        this.f7306c = d70Var;
        this.f7307d = g90Var;
        this.f7308e = jk0Var;
        this.f7309f = aj0Var;
    }
}
