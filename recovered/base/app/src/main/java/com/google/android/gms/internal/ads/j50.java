package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f9279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f9280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f9281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f9282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9283f;

    public j50(e20 e20Var, k20 k20Var, y50 y50Var, nt1 nt1Var, mt1 mt1Var) {
        this.f9278a = 8;
        this.f9281d = e20Var;
        this.f9282e = k20Var;
        this.f9280c = y50Var;
        this.f9283f = nt1Var;
        this.f9279b = mt1Var;
    }

    public h70 a() {
        return new h70(((y50) this.f9280c).a(), (String) ((y50) this.f9283f).f14767b.f15754d, (aj0) this.f9281d.zzb(), ((y50) this.f9279b).f14767b.t(), (String) this.f9282e.zzb());
    }

    public fi0 b() {
        return new fi0(((e20) this.f9281d).a(), ((d60) this.f9283f).b(), (di0) ((mt1) this.f9279b).zzb(), ((ox) this.f9280c).a(), ((b20) this.f9282e).zzb());
    }

    public po0 c() {
        mr mrVar = new mr(14);
        Context contextA = ((e20) this.f9281d).a();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f9282e.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new po0(mrVar, contextA, scheduledExecutorService, jyVar, ((wo0) this.f9283f).f14269b.f295b, ((qv) ((wo0) this.f9280c).f14269b.f296c).H, ((qv) ((wo0) this.f9279b).f14269b.f296c).G);
    }

    public xo0 d() {
        ey eyVar = (ey) this.f9281d.zzb();
        boolean z2 = ((qv) ((wo0) this.f9283f).f14269b.f296c).G;
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        nn1.c(((qv) ((wo0) this.f9280c).f14269b.f296c).f12174d);
        return new xo0(eyVar, z2, jyVar, (ScheduledExecutorService) this.f9282e.zzb(), ((wo0) this.f9279b).a().intValue());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f9278a) {
            case 0:
                return new i50(((e20) this.f9281d).a(), (u00) ((a50) this.f9283f).f6142b.f8824e, ((y50) this.f9280c).a(), ((k20) this.f9282e).a(), (si0) ((mt1) this.f9279b).zzb());
            case 1:
                s70 s70Var = (s70) ((mt1) this.f9279b).zzb();
                hq0 hq0VarA = ((y50) this.f9280c).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f9281d.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new s60(s70Var, hq0VarA, scheduledExecutorService, jyVar, (String) ((y50) this.f9282e).f14767b.f15754d, (l80) ((mt1) this.f9283f).zzb());
            case 2:
                return a();
            case 3:
                return new ka0(((e20) this.f9281d).a(), (u00) ((fa0) this.f9283f).f7948b.f11259c, ((y50) this.f9280c).a(), ((k20) this.f9282e).a(), (si0) ((mt1) this.f9279b).zzb());
            case 4:
                Map mapZzb = ((pt1) this.f9281d).zzb();
                Map mapZzb2 = ((pt1) this.f9282e).zzb();
                Map mapZzb3 = ((pt1) this.f9283f).zzb();
                mb0 mb0Var = (mb0) ((qa0) this.f9280c).f11967a.f11258b;
                nn1.c(mb0Var);
                return new na0(mapZzb, mapZzb2, mapZzb3, (mt1) this.f9279b, mb0Var);
            case 5:
                return new vc0((Executor) this.f9281d.zzb(), (p40) ((mt1) this.f9279b).zzb(), (t90) ((mt1) this.f9282e).zzb(), (w30) ((mt1) this.f9283f).zzb(), (u60) ((mt1) this.f9280c).zzb());
            case 6:
                Context contextA = ((e20) this.f9281d).a();
                String packageName = ((e20) ((j30) this.f9283f).f9262b).a().getPackageName();
                nn1.c(packageName);
                a8.a aVarA = ((k20) this.f9282e).a();
                qj qjVar = (qj) this.f9280c.zzb();
                String str = (String) ((mt1) this.f9279b).zzb();
                pj pjVar = new pj(new b1.p(contextA, 4));
                gk gkVarA = hk.A();
                int i4 = aVarA.f275b;
                gkVarA.c();
                ((hk) gkVarA.f6964b).B(i4);
                int i10 = aVarA.f276c;
                gkVarA.c();
                ((hk) gkVarA.f6964b).C(i10);
                int i11 = true != aVarA.f277d ? 2 : 0;
                gkVarA.c();
                ((hk) gkVarA.f6964b).z(i11);
                pjVar.a(new hx(qjVar, packageName, (hk) gkVarA.e(), str, 15));
                return pjVar;
            case 7:
                return b();
            case 8:
                return new si0(((e20) this.f9281d).a(), ((k20) this.f9282e).a(), ((y50) this.f9280c).a(), (u00) ((nt1) this.f9283f).zzb(), (se0) this.f9279b.zzb());
            case 9:
                return new rj0((Context) ((mt1) this.f9279b).zzb(), (Executor) this.f9281d.zzb(), (y20) ((ot1) this.f9283f).f11405a, (gq0) this.f9282e.zzb(), (se0) this.f9280c.zzb());
            case 10:
                return new fk0((q20) this.f9281d.zzb(), ((e70) this.f9282e).f7575b.a(), ((h90) this.f9283f).f8598b, (jk0) ((mt1) this.f9279b).zzb(), (aj0) ((mt1) this.f9280c).zzb());
            case 11:
                b9.a aVar = (b9.a) this.f9281d.zzb();
                lk0 lk0Var = (lk0) this.f9280c;
                zq0 zq0Var = new zq0(25, (yq0) lk0Var.f10243b.zzb(), (fe0) lk0Var.f10244c.zzb(), (se0) lk0Var.f10245d.zzb());
                aj0 aj0Var = (aj0) ((mt1) this.f9279b).zzb();
                wt0 wt0Var = (wt0) this.f9282e.zzb();
                jk0 jk0Var = (jk0) ((wy0) this.f9283f).f14356b;
                return jk0Var != null ? jk0Var : new jk0(aVar, zq0Var, aj0Var, wt0Var);
            case 12:
                return new rj0((Context) ((mt1) this.f9279b).zzb(), (v20) ((ot1) this.f9282e).f11405a, (es0) ((mt1) this.f9283f).zzb(), (ra1) this.f9281d.zzb(), (fm) ((el0) this.f9280c).f7665b.f7314b);
            case 13:
                return new nl0((Context) this.f9281d.zzb(), (v7.x) ((pa0) this.f9282e).f11575a.f11259c, ((g70) ((rt1) this.f9283f)).a(), ((x40) ((q30) this.f9280c).f11890b).a(), (se0) this.f9279b.zzb());
            case 14:
                return c();
            case 15:
                return d();
            case 16:
                return new wp0((Context) ((ot1) this.f9283f).f11405a, (Executor) this.f9281d.zzb(), (q20) this.f9282e.zzb(), (rl0) ((mt1) this.f9279b).zzb(), (yp0) ((mt1) this.f9280c).zzb(), new qq0());
            case 17:
                Context context = (Context) ((ot1) this.f9281d).f11405a;
                oz0 oz0Var = (oz0) ((mt1) this.f9279b).zzb();
                ExecutorService executorService = (ExecutorService) ((ot1) this.f9282e).f11405a;
                nz0 nz0Var = (nz0) ((mt1) this.f9283f).zzb();
                bz0 bz0Var = (bz0) ((ot1) this.f9280c).f11405a;
                return new d01(context, oz0Var, executorService, nz0Var, new Random(), bz0Var.W().z(), bz0Var.W().B(), bz0Var.W().C(), bz0Var.W().A(), bz0Var.U(), bz0Var.N(), bz0Var.L() - 1);
            default:
                return new o11((zd) ((ot1) this.f9283f).f11405a, (e11) this.f9281d.zzb(), (Map) ((ot1) this.f9280c).f11405a, (Context) this.f9282e.zzb(), (a41) this.f9279b.zzb(), 1);
        }
    }

    public j50(e20 e20Var, j30 j30Var, k20 k20Var, rt1 rt1Var, mt1 mt1Var) {
        this.f9278a = 6;
        this.f9281d = e20Var;
        this.f9283f = j30Var;
        this.f9282e = k20Var;
        this.f9280c = rt1Var;
        this.f9279b = mt1Var;
    }

    public j50(y50 y50Var, y50 y50Var2, mt1 mt1Var, y50 y50Var3, mt1 mt1Var2) {
        this.f9278a = 2;
        this.f9280c = y50Var;
        this.f9283f = y50Var2;
        this.f9281d = mt1Var;
        this.f9279b = y50Var3;
        this.f9282e = mt1Var2;
    }

    public j50(wy0 wy0Var, rt1 rt1Var, lk0 lk0Var, mt1 mt1Var, rt1 rt1Var2) {
        this.f9278a = 11;
        this.f9283f = wy0Var;
        this.f9281d = rt1Var;
        this.f9280c = lk0Var;
        this.f9279b = mt1Var;
        this.f9282e = rt1Var2;
    }

    public j50(mt1 mt1Var, y50 y50Var, mt1 mt1Var2, y50 y50Var2, mt1 mt1Var3) {
        this.f9278a = 1;
        this.f9279b = mt1Var;
        this.f9280c = y50Var;
        this.f9281d = mt1Var2;
        this.f9282e = y50Var2;
        this.f9283f = mt1Var3;
    }

    public j50(mt1 mt1Var, ot1 ot1Var, mt1 mt1Var2, rt1 rt1Var, el0 el0Var) {
        this.f9278a = 12;
        this.f9279b = mt1Var;
        this.f9282e = ot1Var;
        this.f9283f = mt1Var2;
        this.f9281d = rt1Var;
        this.f9280c = el0Var;
    }

    public j50(mt1 mt1Var, rt1 rt1Var, ot1 ot1Var, rt1 rt1Var2, rt1 rt1Var3) {
        this.f9278a = 9;
        this.f9279b = mt1Var;
        this.f9281d = rt1Var;
        this.f9283f = ot1Var;
        this.f9282e = rt1Var2;
        this.f9280c = rt1Var3;
    }

    public /* synthetic */ j50(nt1 nt1Var, nt1 nt1Var2, nt1 nt1Var3, mt1 mt1Var, rt1 rt1Var, int i4) {
        this.f9278a = i4;
        this.f9281d = nt1Var;
        this.f9282e = nt1Var2;
        this.f9283f = nt1Var3;
        this.f9279b = mt1Var;
        this.f9280c = rt1Var;
    }

    public j50(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2, mt1 mt1Var3) {
        this.f9278a = 16;
        this.f9283f = ot1Var;
        this.f9281d = mt1Var;
        this.f9282e = ot1Var2;
        this.f9279b = mt1Var2;
        this.f9280c = mt1Var3;
    }

    public j50(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var2) {
        this.f9278a = 18;
        this.f9283f = ot1Var;
        this.f9281d = mt1Var;
        this.f9280c = ot1Var2;
        this.f9282e = ot1Var3;
        this.f9279b = mt1Var2;
    }

    public j50(rt1 rt1Var, d60 d60Var, mt1 mt1Var, ox oxVar, rt1 rt1Var2) {
        this.f9278a = 7;
        this.f9281d = rt1Var;
        this.f9283f = d60Var;
        this.f9279b = mt1Var;
        this.f9280c = oxVar;
        this.f9282e = rt1Var2;
    }

    public /* synthetic */ j50(rt1 rt1Var, nt1 nt1Var, nt1 nt1Var2, rt1 rt1Var2, rt1 rt1Var3, int i4) {
        this.f9278a = i4;
        this.f9281d = rt1Var;
        this.f9283f = nt1Var;
        this.f9280c = nt1Var2;
        this.f9282e = rt1Var2;
        this.f9279b = rt1Var3;
    }

    public /* synthetic */ j50(rt1 rt1Var, rt1 rt1Var2, nt1 nt1Var, nt1 nt1Var2, rt1 rt1Var3, int i4) {
        this.f9278a = i4;
        this.f9281d = rt1Var;
        this.f9282e = rt1Var2;
        this.f9283f = nt1Var;
        this.f9280c = nt1Var2;
        this.f9279b = rt1Var3;
    }

    public /* synthetic */ j50(Object obj, mt1 mt1Var, Object obj2, mt1 mt1Var2, Object obj3, int i4) {
        this.f9278a = i4;
        this.f9281d = (rt1) obj;
        this.f9279b = mt1Var;
        this.f9282e = (rt1) obj2;
        this.f9283f = mt1Var2;
        this.f9280c = (rt1) obj3;
    }
}
