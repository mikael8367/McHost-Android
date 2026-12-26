package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x30 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f14415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f14416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f14417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f14418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f14419g;

    public x30(e20 e20Var, b20 b20Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f14413a = 0;
        this.f14414b = e20Var;
        this.f14415c = b20Var;
        this.f14418f = mt1Var;
        this.f14419g = mt1Var2;
        this.f14416d = mt1Var3;
        this.f14417e = mt1Var4;
    }

    public ib a() {
        Context contextA = ((e20) this.f14414b).a();
        qs0 qs0Var = (qs0) ((mt1) this.f14418f).zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new ib(contextA, qs0Var, jyVar, (ScheduledExecutorService) this.f14415c.zzb(), (s50) ((mt1) this.f14419g).zzb(), (jk0) ((mt1) this.f14416d).zzb(), (vt0) ((mt1) this.f14417e).zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14413a) {
            case 0:
                Context contextA = ((e20) this.f14414b).a();
                z7.b0 b0VarZzb = ((b20) this.f14415c).zzb();
                ui0 ui0Var = (ui0) ((mt1) this.f14418f).zzb();
                be0 be0Var = (be0) ((mt1) this.f14419g).zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new w30(contextA, b0VarZzb, ui0Var, be0Var, jyVar, (ra1) this.f14416d.zzb(), (ScheduledExecutorService) this.f14417e.zzb());
            case 1:
                return new z60(((y50) this.f14418f).b(), ((y50) this.f14419g).a(), (b9.a) this.f14414b.zzb(), (se0) this.f14415c.zzb(), (ScheduledExecutorService) this.f14416d.zzb(), (wt0) this.f14417e.zzb());
            case 2:
                d50 d50Var = (d50) this.f14417e;
                ix ixVar = new ix(((e20) d50Var.f7146b).a(), ((g70) d50Var.f7147c).a().f12493g);
                Context contextA2 = ((e20) this.f14414b).a();
                kx kxVar = (kx) this.f14415c.zzb();
                u00 u00Var = (u00) ((fa0) this.f14418f).f7948b.f11259c;
                return new ma0(ixVar, contextA2, kxVar, u00Var == null ? null : u00Var.zzD(), (qj) this.f14416d.zzb(), ((y50) this.f14419g).a());
            case 3:
                q20 q20Var = (q20) this.f14414b.zzb();
                d70 d70VarA = ((e70) this.f14416d).f7575b.a();
                g90 g90Var = ((h90) this.f14417e).f8598b;
                oa0 oa0Var = (oa0) ((q30) this.f14419g).f11890b;
                o80 o80VarZzb = ((v40) this.f14415c).zzb();
                jk0 jk0Var = (jk0) ((mt1) this.f14418f).zzb();
                q20 q20Var2 = q20Var.f11837b;
                d70 d70Var = new d70(d70VarA);
                wy0 wy0Var = null;
                dl0 dl0Var = new dl0(wy0Var, 0);
                zu zuVar = new zu(o80VarZzb, wy0Var);
                ry0 ry0Var = new ry0(wy0Var, 14);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.N4)).booleanValue()) {
                    wy0Var = new wy0(29);
                    wy0Var.f14356b = jk0Var;
                }
                nn1.d(g90Var, g90.class);
                if (wy0Var == null) {
                    wy0Var = new wy0(29);
                }
                nn1.d(oa0Var, oa0.class);
                s50 s50Var = (s50) new v20(q20Var2, ry0Var, oa0Var, new o90(15), g90Var, d70Var, wy0Var, dl0Var, zuVar, null, null).f13772s.zzb();
                nn1.c(s50Var);
                return s50Var;
            case 4:
                Context contextA3 = ((e20) this.f14414b).a();
                rq0 rq0VarA = ((g70) this.f14416d).a();
                ox oxVar = (ox) this.f14417e;
                jy jyVar2 = ky.f9964b;
                nn1.c(jyVar2);
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                hx hxVar = new hx(jyVar2, jyVar3, new dh0((Context) ((af0) oxVar.f11422b).f6209b.zzb(), jyVar3, 0), mt1.b((x30) oxVar.f11423c), 16);
                nn1.c(jyVar3);
                return new bh0(contextA3, rq0VarA, hxVar, jyVar3, (ScheduledExecutorService) this.f14415c.zzb(), (di0) ((mt1) this.f14418f).zzb(), (qs0) ((mt1) this.f14419g).zzb());
            case 5:
                Context contextA4 = ((e20) this.f14414b).a();
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                mr mrVar = new mr(11);
                q20 q20Var3 = (q20) ((j20) this.f14415c).f9255a.f11405a;
                nn1.c(q20Var3);
                return new wh0(contextA4, jyVar4, mrVar, q20Var3, new dl0(((m20) ((j30) this.f14418f).f9262b).zzb(), 27), (ArrayDeque) this.f14416d.zzb(), (rs0) this.f14417e.zzb(), (y10) this.f14419g.zzb());
            case 6:
                return a();
            case 7:
                return new dk0((q20) this.f14414b.zzb(), (oa0) ((q30) this.f14415c).f11890b, ((e70) this.f14416d).f7575b.a(), ((h90) this.f14417e).f8598b, (jk0) ((mt1) this.f14418f).zzb(), (aj0) ((mt1) this.f14419g).zzb());
            case 8:
                return new dk0((q20) this.f14414b.zzb(), ((e70) this.f14415c).f7575b.a(), ((el0) this.f14416d).f7665b, ((h90) this.f14417e).f8598b, (jk0) ((mt1) this.f14418f).zzb(), (aj0) ((mt1) this.f14419g).zzb());
            case 9:
                return new dk0((q20) this.f14414b.zzb(), ((e70) this.f14415c).f7575b.a(), ((h90) this.f14416d).f8598b, ((e70) this.f14417e).f7575b.f7175d, (jk0) ((mt1) this.f14418f).zzb(), (aj0) ((mt1) this.f14419g).zzb());
            case 10:
                z7.b0 b0VarZzb2 = ((b20) this.f14414b).zzb();
                Context contextA5 = ((e20) this.f14415c).a();
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new no0(b0VarZzb2, contextA5, jyVar5, (ScheduledExecutorService) this.f14416d.zzb(), new xl(((e20) ((j30) this.f14418f).f9262b).a(), 1), ((g70) this.f14419g).a(), ((k20) this.f14417e).a());
            case 11:
                return new cp0((Context) ((ot1) this.f14417e).f11405a, (Executor) this.f14414b.zzb(), (q20) this.f14415c.zzb(), ((sp0) this.f14419g).a(), (bp0) ((mt1) this.f14418f).zzb(), new qq0(), ((k20) this.f14416d).a());
            case 12:
                return new cq0((Context) ((ot1) this.f14416d).f11405a, (Executor) this.f14414b.zzb(), (q20) this.f14415c.zzb(), ((sp0) this.f14417e).a(), (yp0) ((mt1) this.f14418f).zzb(), new qq0(), (oq0) ((mt1) this.f14419g).zzb());
            case 13:
                return new vq0((wt0) this.f14414b.zzb(), (ut0) this.f14415c.zzb(), ((y50) this.f14417e).a(), ((y50) this.f14419g).f14767b.t(), (w30) ((mt1) this.f14418f).zzb(), (qs0) this.f14416d.zzb());
            case 14:
                Context contextA6 = ((e20) this.f14415c).a();
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                return new wt0(contextA6, jyVar6, (sa1) ((mt1) this.f14418f).zzb(), (a8.p) this.f14414b.zzb(), (ut0) ((mt1) this.f14419g).zzb(), (rs0) ((mt1) this.f14416d).zzb(), (y10) ((mt1) this.f14417e).zzb());
            case 15:
                return new cu0((pu0) ((mt1) this.f14418f).zzb(), ((i20) this.f14414b).a(), ((e20) this.f14415c).a(), (b9.a) ((mt1) this.f14419g).zzb(), (au0) ((mt1) this.f14416d).zzb(), ((b20) this.f14417e).zzb());
            case 16:
                return new r11((zd) ((ot1) this.f14416d).f11405a, (e11) this.f14414b.zzb(), (jz0) ((ot1) this.f14417e).f11405a, (Context) ((ot1) this.f14418f).f11405a, (Map) ((ot1) this.f14419g).f11405a, (a41) this.f14415c.zzb());
            default:
                return new b31((Context) this.f14414b.zzb(), (ExecutorService) this.f14415c.zzb(), (bz0) this.f14416d.zzb(), (nz0) this.f14417e.zzb(), (a41) this.f14419g.zzb(), (c31) ((mt1) this.f14418f).zzb());
        }
    }

    public x30(e20 e20Var, mt1 mt1Var, rt1 rt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f14413a = 14;
        this.f14415c = e20Var;
        this.f14418f = mt1Var;
        this.f14414b = rt1Var;
        this.f14419g = mt1Var2;
        this.f14416d = mt1Var3;
        this.f14417e = mt1Var4;
    }

    public x30(d50 d50Var, e20 e20Var, mt1 mt1Var, fa0 fa0Var, nt1 nt1Var, y50 y50Var) {
        this.f14413a = 2;
        this.f14417e = d50Var;
        this.f14414b = e20Var;
        this.f14415c = mt1Var;
        this.f14418f = fa0Var;
        this.f14416d = nt1Var;
        this.f14419g = y50Var;
    }

    public x30(y50 y50Var, y50 y50Var2, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f14413a = 1;
        this.f14418f = y50Var;
        this.f14419g = y50Var2;
        this.f14414b = mt1Var;
        this.f14415c = mt1Var2;
        this.f14416d = mt1Var3;
        this.f14417e = mt1Var4;
    }

    public x30(mt1 mt1Var, i20 i20Var, e20 e20Var, mt1 mt1Var2, mt1 mt1Var3, b20 b20Var) {
        this.f14413a = 15;
        this.f14418f = mt1Var;
        this.f14414b = i20Var;
        this.f14415c = e20Var;
        this.f14419g = mt1Var2;
        this.f14416d = mt1Var3;
        this.f14417e = b20Var;
    }

    public x30(mt1 mt1Var, mt1 mt1Var2, y50 y50Var, y50 y50Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f14413a = 13;
        this.f14414b = mt1Var;
        this.f14415c = mt1Var2;
        this.f14417e = y50Var;
        this.f14419g = y50Var2;
        this.f14418f = mt1Var3;
        this.f14416d = mt1Var4;
    }

    public x30(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, sp0 sp0Var, mt1 mt1Var2, k20 k20Var) {
        this.f14413a = 11;
        this.f14417e = ot1Var;
        this.f14414b = mt1Var;
        this.f14415c = ot1Var2;
        this.f14419g = sp0Var;
        this.f14418f = mt1Var2;
        this.f14416d = k20Var;
    }

    public x30(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, sp0 sp0Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f14413a = 12;
        this.f14416d = ot1Var;
        this.f14414b = mt1Var;
        this.f14415c = ot1Var2;
        this.f14417e = sp0Var;
        this.f14418f = mt1Var2;
        this.f14419g = mt1Var3;
    }

    public x30(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, ot1 ot1Var3, ot1 ot1Var4, mt1 mt1Var2) {
        this.f14413a = 16;
        this.f14416d = ot1Var;
        this.f14414b = mt1Var;
        this.f14417e = ot1Var2;
        this.f14418f = ot1Var3;
        this.f14419g = ot1Var4;
        this.f14415c = mt1Var2;
    }

    public x30(ot1 ot1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f14413a = 17;
        this.f14414b = ot1Var;
        this.f14415c = ot1Var2;
        this.f14416d = ot1Var3;
        this.f14417e = mt1Var;
        this.f14419g = mt1Var2;
        this.f14418f = mt1Var3;
    }

    public x30(rt1 rt1Var, e70 e70Var, h90 h90Var, q30 q30Var, rt1 rt1Var2, mt1 mt1Var) {
        this.f14413a = 3;
        this.f14414b = rt1Var;
        this.f14416d = e70Var;
        this.f14417e = h90Var;
        this.f14419g = q30Var;
        this.f14415c = rt1Var2;
        this.f14418f = mt1Var;
    }

    public x30(rt1 rt1Var, g70 g70Var, ox oxVar, rt1 rt1Var2, mt1 mt1Var, mt1 mt1Var2) {
        this.f14413a = 4;
        this.f14414b = rt1Var;
        this.f14416d = g70Var;
        this.f14417e = oxVar;
        this.f14415c = rt1Var2;
        this.f14418f = mt1Var;
        this.f14419g = mt1Var2;
    }

    public x30(rt1 rt1Var, mt1 mt1Var, rt1 rt1Var2, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f14413a = 6;
        this.f14414b = rt1Var;
        this.f14418f = mt1Var;
        this.f14415c = rt1Var2;
        this.f14419g = mt1Var2;
        this.f14416d = mt1Var3;
        this.f14417e = mt1Var4;
    }

    public /* synthetic */ x30(rt1 rt1Var, nt1 nt1Var, nt1 nt1Var2, nt1 nt1Var3, mt1 mt1Var, mt1 mt1Var2, int i4) {
        this.f14413a = i4;
        this.f14414b = rt1Var;
        this.f14415c = nt1Var;
        this.f14416d = nt1Var2;
        this.f14417e = nt1Var3;
        this.f14418f = mt1Var;
        this.f14419g = mt1Var2;
    }

    public x30(rt1 rt1Var, rt1 rt1Var2, j30 j30Var, rt1 rt1Var3, rt1 rt1Var4, rt1 rt1Var5) {
        this.f14413a = 5;
        this.f14414b = rt1Var;
        this.f14415c = rt1Var2;
        this.f14418f = j30Var;
        this.f14416d = rt1Var3;
        this.f14417e = rt1Var4;
        this.f14419g = rt1Var5;
    }

    public x30(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, j30 j30Var, g70 g70Var, rt1 rt1Var4) {
        this.f14413a = 10;
        this.f14414b = rt1Var;
        this.f14415c = rt1Var2;
        this.f14416d = rt1Var3;
        this.f14418f = j30Var;
        this.f14419g = g70Var;
        this.f14417e = rt1Var4;
    }
}
