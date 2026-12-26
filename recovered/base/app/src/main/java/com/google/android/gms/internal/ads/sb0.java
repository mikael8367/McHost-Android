package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sb0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12760a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f12761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f12762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f12763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f12764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f12765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f12766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f12767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rt1 f12768i;

    public sb0(b20 b20Var, g70 g70Var, rt1 rt1Var, q30 q30Var, nt1 nt1Var, nt1 nt1Var2, mt1 mt1Var, mt1 mt1Var2) {
        this.f12762c = b20Var;
        this.f12765f = g70Var;
        this.f12763d = rt1Var;
        this.f12766g = q30Var;
        this.f12767h = nt1Var;
        this.f12768i = nt1Var2;
        this.f12764e = mt1Var;
        this.f12761b = mt1Var2;
    }

    public rb0 a() {
        z7.b0 b0VarZzb = ((b20) this.f12762c).zzb();
        rq0 rq0VarA = ((g70) this.f12765f).a();
        kb0 kb0Var = (kb0) this.f12763d.zzb();
        ib0 ib0VarA = ((q30) this.f12766g).a();
        yb0 yb0Var = (yb0) ((nt1) this.f12767h).zzb();
        cc0 cc0Var = (cc0) ((nt1) this.f12768i).zzb();
        Executor executor = (Executor) this.f12764e.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new rb0(b0VarZzb, rq0VarA, kb0Var, ib0VarA, yb0Var, cc0Var, executor, jyVar, (gb0) this.f12761b.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f12760a) {
            case 0:
                return a();
            case 1:
                return new id0((i70) this.f12761b.zzb(), (y70) ((mt1) this.f12764e).zzb(), (e80) this.f12762c.zzb(), (i80) ((mt1) this.f12765f).zzb(), (z80) this.f12763d.zzb(), ((y50) this.f12766g).a(), ((y50) this.f12767h).f14767b.t(), (w30) ((mt1) this.f12768i).zzb());
            case 2:
                return new qe0(((e20) this.f12762c).a(), (xe0) this.f12763d.zzb(), ((l20) this.f12764e).zzb(), ((g70) this.f12765f).a(), (String) this.f12761b.zzb(), (String) this.f12766g.zzb(), (qf) this.f12767h.zzb(), (g8.d) this.f12768i.zzb());
            case 3:
                return new gg0((ig0) this.f12761b.zzb(), (qg0) ((mt1) this.f12762c).zzb(), (wf0) ((mt1) this.f12763d).zzb(), ((e20) this.f12764e).a(), ((k20) this.f12765f).a(), (bg0) ((mt1) this.f12766g).zzb(), (og0) ((mt1) this.f12767h).zzb(), new lx(), new lx(), ((g20) this.f12768i).zzb());
            case 4:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new bo0(jyVar, (ScheduledExecutorService) this.f12762c.zzb(), (String) this.f12763d.zzb(), (jl0) this.f12764e.zzb(), (Context) this.f12761b.zzb(), ((g70) this.f12765f).a(), (hl0) ((mt1) this.f12766g).zzb(), (ge0) this.f12767h.zzb(), (uf0) this.f12768i.zzb());
            case 5:
                return new eq0((String) ((ot1) this.f12765f).f11405a, (cq0) this.f12761b.zzb(), (Context) ((ot1) this.f12766g).f11405a, (yp0) ((mt1) this.f12767h).zzb(), (oq0) ((mt1) this.f12768i).zzb(), ((k20) this.f12762c).a(), (qf) this.f12763d.zzb(), (se0) this.f12764e.zzb());
            default:
                return new pu0(((e20) this.f12762c).a(), ((k20) this.f12763d).a(), (ScheduledExecutorService) this.f12761b.zzb(), (yr0) ((mt1) this.f12764e).zzb(), zq0.n(((d20) this.f12765f).f7117b.a()), (b9.a) ((mt1) this.f12766g).zzb(), (au0) ((mt1) this.f12767h).zzb(), ((i20) this.f12768i).a());
        }
    }

    public sb0(e20 e20Var, k20 k20Var, mt1 mt1Var, mt1 mt1Var2, d20 d20Var, mt1 mt1Var3, mt1 mt1Var4, i20 i20Var) {
        this.f12762c = e20Var;
        this.f12763d = k20Var;
        this.f12761b = mt1Var;
        this.f12764e = mt1Var2;
        this.f12765f = d20Var;
        this.f12766g = mt1Var3;
        this.f12767h = mt1Var4;
        this.f12768i = i20Var;
    }

    public sb0(e20 e20Var, mt1 mt1Var, l20 l20Var, g70 g70Var, mt1 mt1Var2, rt1 rt1Var, mt1 mt1Var3, mt1 mt1Var4) {
        this.f12762c = e20Var;
        this.f12763d = mt1Var;
        this.f12764e = l20Var;
        this.f12765f = g70Var;
        this.f12761b = mt1Var2;
        this.f12766g = rt1Var;
        this.f12767h = mt1Var3;
        this.f12768i = mt1Var4;
    }

    public sb0(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, e20 e20Var, k20 k20Var, mt1 mt1Var4, mt1 mt1Var5, g20 g20Var) {
        this.f12761b = mt1Var;
        this.f12762c = mt1Var2;
        this.f12763d = mt1Var3;
        this.f12764e = e20Var;
        this.f12765f = k20Var;
        this.f12766g = mt1Var4;
        this.f12767h = mt1Var5;
        this.f12768i = g20Var;
    }

    public sb0(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, y50 y50Var, y50 y50Var2, mt1 mt1Var6) {
        this.f12761b = mt1Var;
        this.f12764e = mt1Var2;
        this.f12762c = mt1Var3;
        this.f12765f = mt1Var4;
        this.f12763d = mt1Var5;
        this.f12766g = y50Var;
        this.f12767h = y50Var2;
        this.f12768i = mt1Var6;
    }

    public sb0(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2, mt1 mt1Var3, k20 k20Var, mt1 mt1Var4, mt1 mt1Var5) {
        this.f12765f = ot1Var;
        this.f12761b = mt1Var;
        this.f12766g = ot1Var2;
        this.f12767h = mt1Var2;
        this.f12768i = mt1Var3;
        this.f12762c = k20Var;
        this.f12763d = mt1Var4;
        this.f12764e = mt1Var5;
    }

    public sb0(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, mt1 mt1Var, g70 g70Var, mt1 mt1Var2, rt1 rt1Var4, rt1 rt1Var5) {
        this.f12762c = rt1Var;
        this.f12763d = rt1Var2;
        this.f12764e = rt1Var3;
        this.f12761b = mt1Var;
        this.f12765f = g70Var;
        this.f12766g = mt1Var2;
        this.f12767h = rt1Var4;
        this.f12768i = rt1Var5;
    }
}
