package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fb0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7954a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f7955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f7956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f7957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f7958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f7959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mt1 f7960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mt1 f7961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mt1 f7962i;
    public final rt1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rt1 f7963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final rt1 f7964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final mt1 f7965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final mt1 f7966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final nt1 f7967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final rt1 f7968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final rt1 f7969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final rt1 f7970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final rt1 f7971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final rt1 f7972t;

    public fb0(d60 d60Var, mt1 mt1Var, q30 q30Var, nt1 nt1Var, sb0 sb0Var, rt1 rt1Var, qa0 qa0Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, mt1 mt1Var6, nb0 nb0Var, mt1 mt1Var7, k20 k20Var, e20 e20Var, mt1 mt1Var8, mt1 mt1Var9, mt1 mt1Var10) {
        this.f7967o = d60Var;
        this.f7956c = mt1Var;
        this.f7968p = q30Var;
        this.f7969q = nt1Var;
        this.f7970r = sb0Var;
        this.f7957d = rt1Var;
        this.f7958e = qa0Var;
        this.f7955b = mt1Var2;
        this.f7960g = mt1Var3;
        this.f7961h = mt1Var4;
        this.f7962i = mt1Var5;
        this.f7965m = mt1Var6;
        this.f7972t = nb0Var;
        this.f7959f = mt1Var7;
        this.j = k20Var;
        this.f7963k = e20Var;
        this.f7966n = mt1Var8;
        this.f7971s = mt1Var9;
        this.f7964l = mt1Var10;
    }

    public rc0 a() {
        Context context = (Context) this.f7955b.zzb();
        kc0 kc0Var = (kc0) this.f7956c.zzb();
        qf qfVar = (qf) this.f7957d.zzb();
        a8.a aVarA = ((k20) this.f7958e).a();
        mr mrVar = ((d30) this.f7959f).f7121a;
        u0.m mVarA = d30.a();
        pj pjVar = (pj) this.f7960g.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new rc0(context, kc0Var, qfVar, aVarA, mVarA, pjVar, jyVar, ((g70) this.f7967o).a(), (xc0) this.f7961h.zzb(), (yd0) this.f7962i.zzb(), (ScheduledExecutorService) this.j.zzb(), (se0) this.f7963k.zzb(), (wt0) this.f7964l.zzb(), (ji0) this.f7968p.zzb(), (nd0) this.f7965m.zzb(), (oi0) this.f7969q.zzb(), (tq0) this.f7970r.zzb(), (qe0) this.f7966n.zzb(), (df0) this.f7971s.zzb(), (t60) this.f7972t.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7954a) {
            case 0:
                ib ibVarA = ((d60) this.f7967o).a();
                Executor executor = (Executor) this.f7956c.zzb();
                ib0 ib0VarA = ((q30) this.f7968p).a();
                lb0 lb0Var = (lb0) ((nt1) this.f7969q).zzb();
                rb0 rb0VarA = ((sb0) this.f7970r).a();
                kb0 kb0Var = (kb0) this.f7957d.zzb();
                mb0 mb0Var = (mb0) ((qa0) this.f7958e).f11967a.f11258b;
                nn1.c(mb0Var);
                jt1 jt1VarB = mt1.b(this.f7955b);
                jt1 jt1VarB2 = mt1.b(this.f7960g);
                jt1 jt1VarB3 = mt1.b(this.f7961h);
                jt1 jt1VarB4 = mt1.b(this.f7962i);
                jt1 jt1VarB5 = mt1.b(this.f7965m);
                nb0 nb0Var = (nb0) this.f7972t;
                ix ixVar = new ix(((e20) nb0Var.f10837c).a(), nb0Var.f10836b.a().f12493g);
                qf qfVar = (qf) this.f7959f.zzb();
                a8.a aVarA = ((k20) this.j).a();
                Context contextA = ((e20) this.f7963k).a();
                gb0 gb0Var = (gb0) this.f7966n.zzb();
                sl0 sl0Var = (sl0) ((mt1) this.f7971s).zzb();
                return new db0(ibVarA, executor, ib0VarA, lb0Var, rb0VarA, kb0Var, mb0Var, jt1VarB, jt1VarB2, jt1VarB3, jt1VarB4, jt1VarB5, ixVar, qfVar, aVarA, contextA, gb0Var, sl0Var);
            default:
                return a();
        }
    }

    public fb0(mt1 mt1Var, rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, rt1 rt1Var4, mt1 mt1Var2, g70 g70Var, mt1 mt1Var3, mt1 mt1Var4, rt1 rt1Var5, rt1 rt1Var6, rt1 rt1Var7, rt1 rt1Var8, mt1 mt1Var5, rt1 rt1Var9, rt1 rt1Var10, mt1 mt1Var6, rt1 rt1Var11, rt1 rt1Var12) {
        this.f7955b = mt1Var;
        this.f7956c = rt1Var;
        this.f7957d = rt1Var2;
        this.f7958e = rt1Var3;
        this.f7959f = rt1Var4;
        this.f7960g = mt1Var2;
        this.f7967o = g70Var;
        this.f7961h = mt1Var3;
        this.f7962i = mt1Var4;
        this.j = rt1Var5;
        this.f7963k = rt1Var6;
        this.f7964l = rt1Var7;
        this.f7968p = rt1Var8;
        this.f7965m = mt1Var5;
        this.f7969q = rt1Var9;
        this.f7970r = rt1Var10;
        this.f7966n = mt1Var6;
        this.f7971s = rt1Var11;
        this.f7972t = rt1Var12;
    }
}
