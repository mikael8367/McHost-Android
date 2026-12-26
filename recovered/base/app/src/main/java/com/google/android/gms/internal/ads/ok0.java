package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ok0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11340a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f11341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f11342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f11343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mt1 f11344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mt1 f11345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mt1 f11346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mt1 f11347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mt1 f11348i;
    public final rt1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rt1 f11349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final rt1 f11350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final nt1 f11351m;

    public ok0(ot1 ot1Var, e20 e20Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, k20 k20Var, mm mmVar, mt1 mt1Var6, mt1 mt1Var7, mt1 mt1Var8) {
        this.j = ot1Var;
        this.f11349k = e20Var;
        this.f11341b = mt1Var;
        this.f11342c = mt1Var2;
        this.f11343d = mt1Var3;
        this.f11344e = mt1Var4;
        this.f11345f = mt1Var5;
        this.f11350l = k20Var;
        this.f11351m = mmVar;
        this.f11346g = mt1Var6;
        this.f11347h = mt1Var7;
        this.f11348i = mt1Var8;
    }

    public nk0 a() {
        Context contextA = ((e20) this.j).a();
        es0 es0Var = (es0) this.f11341b.zzb();
        jk0 jk0Var = (jk0) this.f11342c.zzb();
        m70 m70Var = (m70) this.f11343d.zzb();
        vt0 vt0Var = (vt0) this.f11344e.zzb();
        wt0 wt0Var = (wt0) this.f11349k.zzb();
        s50 s50Var = (s50) this.f11345f.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new nk0(contextA, es0Var, jk0Var, m70Var, vt0Var, wt0Var, s50Var, jyVar, (ScheduledExecutorService) this.f11350l.zzb(), (aj0) this.f11346g.zzb(), (qs0) this.f11347h.zzb(), ((x30) this.f11351m).a(), (qe0) this.f11348i.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f11340a) {
            case 0:
                return a();
            default:
                q20 q20Var = (q20) ((ot1) this.j).f11405a;
                Context contextA = ((e20) this.f11349k).a();
                qf qfVar = (qf) this.f11341b.zzb();
                br0 br0Var = (br0) this.f11342c.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new h8.i(q20Var, contextA, qfVar, br0Var, jyVar, (ScheduledExecutorService) this.f11343d.zzb(), (xe0) this.f11344e.zzb(), (wt0) this.f11345f.zzb(), ((k20) this.f11350l).a(), ((mm) this.f11351m).a(), (tq0) this.f11346g.zzb(), (h8.q) this.f11347h.zzb(), (h8.b) this.f11348i.zzb());
        }
    }

    public ok0(rt1 rt1Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, rt1 rt1Var2, mt1 mt1Var5, rt1 rt1Var3, mt1 mt1Var6, mt1 mt1Var7, x30 x30Var, mt1 mt1Var8) {
        this.j = rt1Var;
        this.f11341b = mt1Var;
        this.f11342c = mt1Var2;
        this.f11343d = mt1Var3;
        this.f11344e = mt1Var4;
        this.f11349k = rt1Var2;
        this.f11345f = mt1Var5;
        this.f11350l = rt1Var3;
        this.f11346g = mt1Var6;
        this.f11347h = mt1Var7;
        this.f11351m = x30Var;
        this.f11348i = mt1Var8;
    }
}
