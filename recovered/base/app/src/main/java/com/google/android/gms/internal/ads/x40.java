package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14428a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f14430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f14431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f14432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f14433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f14434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f14435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rt1 f14436i;
    public final rt1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rt1 f14437k;

    public x40(e20 e20Var, mt1 mt1Var, mt1 mt1Var2, k20 k20Var, d30 d30Var, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, mt1 mt1Var6, mt1 mt1Var7, rt1 rt1Var) {
        this.f14431d = e20Var;
        this.f14429b = mt1Var;
        this.f14432e = mt1Var2;
        this.f14433f = k20Var;
        this.f14434g = mt1Var3;
        this.f14435h = mt1Var4;
        this.f14436i = mt1Var5;
        this.j = mt1Var6;
        this.f14437k = mt1Var7;
        this.f14430c = rt1Var;
    }

    public w40 a() {
        ib ibVarA = ((d60) this.f14431d).a();
        Context context = (Context) this.f14430c.zzb();
        iq0 iq0Var = (iq0) ((a50) this.f14434g).f6142b.f8823d;
        nn1.c(iq0Var);
        View view = (View) ((a50) this.f14435h).f6142b.f8822c;
        nn1.c(view);
        u00 u00Var = (u00) ((a50) this.f14436i).f6142b.f8824e;
        p50 p50Var = (p50) ((a50) this.j).f6142b.f8821b;
        mb0 mb0Var = (mb0) ((qa0) this.f14432e).f11967a.f11258b;
        nn1.c(mb0Var);
        return new w40(ibVarA, context, iq0Var, view, u00Var, p50Var, mb0Var, (w90) ((mt1) this.f14429b).zzb(), mt1.b((mn0) this.f14437k), (Executor) this.f14433f.zzb());
    }

    public ch0 b() {
        q20 q20Var = (q20) this.f14430c.zzb();
        Context contextA = ((e20) this.f14432e).a();
        a8.a aVarA = ((k20) this.f14433f).a();
        rq0 rq0VarA = ((g70) this.f14431d).a();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new ch0(q20Var, contextA, aVarA, rq0VarA, jyVar, (String) ((nt1) this.f14434g).zzb(), (qs0) ((mt1) this.f14429b).zzb(), (qe0) ((mt1) this.f14435h).zzb(), new mr(11), (ScheduledExecutorService) this.f14436i.zzb(), (wt0) this.j.zzb(), new q80(((j70) this.f14437k).f9311b.zzb()));
    }

    public gk0 c() {
        return new gk0((q20) this.f14430c.zzb(), ((e70) this.f14431d).f7575b.a(), ((el0) this.f14432e).f7665b, ((h90) this.f14433f).f8598b, (oa0) ((q30) this.f14434g).f11890b, (o80) ((n50) this.f14435h).f10780a.f15778a, (ViewGroup) ((ry0) ((q30) this.f14436i).f11890b).f12567b, (a90) ((mt1) this.f14429b).zzb(), (jk0) ((mt1) this.j).zzb(), (aj0) ((mt1) this.f14437k).zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14428a) {
            case 0:
                return a();
            case 1:
                return new jd0(((e20) this.f14431d).a(), (Executor) ((mt1) this.f14429b).zzb(), (qf) ((mt1) this.f14432e).zzb(), ((k20) this.f14433f).a(), d30.a(), (ji0) ((mt1) this.f14434g).zzb(), (wt0) ((mt1) this.f14435h).zzb(), (se0) ((mt1) this.f14436i).zzb(), (oi0) ((mt1) this.j).zzb(), (tq0) ((mt1) this.f14437k).zzb(), (t60) this.f14430c.zzb());
            case 2:
                return new md0((i70) ((mt1) this.f14429b).zzb(), (y70) ((mt1) this.f14431d).zzb(), (e80) this.f14430c.zzb(), (i80) ((mt1) this.f14434g).zzb(), (z80) this.f14432e.zzb(), (u90) ((mt1) this.f14435h).zzb(), (se0) this.f14433f.zzb(), (wt0) this.f14436i.zzb(), (ji0) this.j.zzb(), (w30) ((mt1) this.f14437k).zzb());
            case 3:
                return b();
            case 4:
                return c();
            default:
                return new t01((ra1) this.f14430c.zzb(), (u01) this.f14432e.zzb(), (e11) this.f14433f.zzb(), (jz0) ((ot1) this.f14431d).f11405a, (String) ((ot1) this.f14434g).f11405a, (zd) ((ot1) this.f14435h).f11405a, (st1) this.f14436i, (st1) this.j, (st1) this.f14429b, (a41) this.f14437k.zzb());
        }
    }

    public x40(d60 d60Var, mt1 mt1Var, a50 a50Var, a50 a50Var2, a50 a50Var3, a50 a50Var4, qa0 qa0Var, mt1 mt1Var2, mn0 mn0Var, mt1 mt1Var3) {
        this.f14431d = d60Var;
        this.f14430c = mt1Var;
        this.f14434g = a50Var;
        this.f14435h = a50Var2;
        this.f14436i = a50Var3;
        this.j = a50Var4;
        this.f14432e = qa0Var;
        this.f14429b = mt1Var2;
        this.f14437k = mn0Var;
        this.f14433f = mt1Var3;
    }

    public x40(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, mt1 mt1Var6, mt1 mt1Var7, mt1 mt1Var8, mt1 mt1Var9, mt1 mt1Var10) {
        this.f14429b = mt1Var;
        this.f14431d = mt1Var2;
        this.f14430c = mt1Var3;
        this.f14434g = mt1Var4;
        this.f14432e = mt1Var5;
        this.f14435h = mt1Var6;
        this.f14433f = mt1Var7;
        this.f14436i = mt1Var8;
        this.j = mt1Var9;
        this.f14437k = mt1Var10;
    }

    public x40(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, ot1 ot1Var, ot1 ot1Var2, ot1 ot1Var3, st1 st1Var, st1 st1Var2, st1 st1Var3, mt1 mt1Var4) {
        this.f14430c = mt1Var;
        this.f14432e = mt1Var2;
        this.f14433f = mt1Var3;
        this.f14431d = ot1Var;
        this.f14434g = ot1Var2;
        this.f14435h = ot1Var3;
        this.f14436i = st1Var;
        this.j = st1Var2;
        this.f14429b = st1Var3;
        this.f14437k = mt1Var4;
    }

    public x40(rt1 rt1Var, e70 e70Var, el0 el0Var, h90 h90Var, q30 q30Var, n50 n50Var, q30 q30Var2, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f14430c = rt1Var;
        this.f14431d = e70Var;
        this.f14432e = el0Var;
        this.f14433f = h90Var;
        this.f14434g = q30Var;
        this.f14435h = n50Var;
        this.f14436i = q30Var2;
        this.f14429b = mt1Var;
        this.j = mt1Var2;
        this.f14437k = mt1Var3;
    }

    public x40(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, g70 g70Var, nt1 nt1Var, mt1 mt1Var, mt1 mt1Var2, rt1 rt1Var4, rt1 rt1Var5, j70 j70Var) {
        this.f14430c = rt1Var;
        this.f14432e = rt1Var2;
        this.f14433f = rt1Var3;
        this.f14431d = g70Var;
        this.f14434g = nt1Var;
        this.f14429b = mt1Var;
        this.f14435h = mt1Var2;
        this.f14436i = rt1Var4;
        this.j = rt1Var5;
        this.f14437k = j70Var;
    }
}
