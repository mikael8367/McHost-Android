package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mm implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f10640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f10643e;

    public mm(e20 e20Var, k20 k20Var, mt1 mt1Var, mt1 mt1Var2) {
        this.f10639a = 15;
        this.f10642d = e20Var;
        this.f10643e = k20Var;
        this.f10640b = mt1Var;
        this.f10641c = mt1Var2;
    }

    public lm a() {
        return new lm((ScheduledExecutorService) ((mt1) this.f10640b).zzb(), (h8.q) ((mt1) this.f10641c).zzb(), (h8.b) ((mt1) this.f10642d).zzb(), (xe0) ((mt1) this.f10643e).zzb());
    }

    public al0 b() {
        return new al0((es0) ((mt1) this.f10640b).zzb(), (ra1) this.f10641c.zzb(), (xi0) this.f10642d.zzb(), (bj0) ((nt1) this.f10643e).zzb(), 0);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10639a) {
            case 0:
                return a();
            case 1:
                z7.b0 b0VarZzb = ((b20) this.f10642d).zzb();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((mt1) this.f10640b).zzb();
                fl0 fl0VarA = ((i20) this.f10643e).a();
                b9.a aVar = (b9.a) ((mt1) this.f10641c).zzb();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.R)).booleanValue()) {
                    return new au0(b0VarZzb, scheduledExecutorService, fl0VarA, aVar);
                }
                return null;
            case 2:
                es0 es0Var = (es0) ((mt1) this.f10640b).zzb();
                ra1 ra1Var = (ra1) this.f10641c.zzb();
                gx gxVar = (gx) this.f10642d;
                return new al0(es0Var, ra1Var, ((k40) this.f10643e).a(), new jj0((Context) gxVar.f8436b.zzb(), (t20) gxVar.f8437c.f11405a, 0), 0);
            case 3:
                es0 es0Var2 = (es0) ((mt1) this.f10640b).zzb();
                ra1 ra1Var2 = (ra1) this.f10641c.zzb();
                gx gxVar2 = (gx) this.f10642d;
                return new al0(es0Var2, ra1Var2, ((k40) this.f10643e).a(), new pj0((Context) gxVar2.f8436b.zzb(), (v20) gxVar2.f8437c.f11405a), 0);
            case 4:
                return new k50(((y50) this.f10643e).a(), (s70) ((mt1) this.f10640b).zzb(), (f80) ((mt1) this.f10641c).zzb(), (l80) ((mt1) this.f10642d).zzb());
            case 5:
                return new i60((b9.a) this.f10641c.zzb(), (j60) this.f10642d.zzb(), ((g70) this.f10643e).a(), (String) ((mt1) this.f10640b).zzb());
            case 6:
                es0 es0Var3 = (es0) ((mt1) this.f10640b).zzb();
                ra1 ra1Var3 = (ra1) this.f10641c.zzb();
                gx gxVar3 = (gx) this.f10642d;
                return new al0(es0Var3, ra1Var3, ((k40) this.f10643e).a(), new jj0((Context) gxVar3.f8436b.zzb(), (y20) gxVar3.f8437c.f11405a, 1), 0);
            case 7:
                yd0 yd0Var = (yd0) this.f10641c.zzb();
                kd0 kd0Var = (kd0) ((wa0) this.f10642d).f14148b.f8822c;
                nn1.c(kd0Var);
                p40 p40Var = (p40) ((mt1) this.f10640b).zzb();
                ta0 ta0Var = (ta0) ((xa0) this.f10643e).f14504b.zzb();
                nn1.c(ta0Var);
                return new yb0(yd0Var, kd0Var, p40Var, ta0Var);
            case 8:
                return new dd0(((e20) this.f10640b).a(), ((q30) this.f10641c).a(), ((sb0) this.f10642d).a(), (db0) ((mn0) this.f10643e).zzb());
            case 9:
                return new ed0((String) ((y50) this.f10640b).f14767b.f15754d, (db0) ((mn0) this.f10641c).zzb(), ((q30) this.f10642d).a(), (se0) this.f10643e.zzb());
            case 10:
                es0 es0Var4 = (es0) ((mt1) this.f10640b).zzb();
                ra1 ra1Var4 = (ra1) this.f10641c.zzb();
                gx gxVar4 = (gx) this.f10642d;
                return new al0(es0Var4, ra1Var4, ((k40) this.f10643e).a(), new jj0((Context) gxVar4.f8436b.zzb(), (b30) gxVar4.f8437c.f11405a, 2), 0);
            case 11:
                return new sg0((rg0) ((mt1) this.f10640b).zzb(), (se0) ((mt1) this.f10641c).zzb(), ((e20) this.f10642d).a(), ((b20) this.f10643e).zzb());
            case 12:
                return new oi0(((e20) this.f10642d).a(), (ji0) ((mt1) this.f10640b).zzb(), (a8.p) this.f10643e.zzb(), (se0) ((mt1) this.f10641c).zzb());
            case 13:
                return b();
            case 14:
                return new al0((es0) ((mt1) this.f10640b).zzb(), (ra1) this.f10641c.zzb(), (fm) ((el0) this.f10642d).f7665b.f7314b, new tk0((y20) ((hf0) this.f10643e).f8629b.f11405a, 1), 1);
            case 15:
                return new rs0(((e20) this.f10642d).a(), ((k20) this.f10643e).a(), (fe0) ((mt1) this.f10640b).zzb(), new mr(11), (y10) ((mt1) this.f10641c).zzb());
            case 16:
                return new iu0((pu0) ((mt1) this.f10640b).zzb(), ((i20) this.f10642d).a(), ((e20) this.f10643e).a(), (b9.a) ((mt1) this.f10641c).zzb());
            case 17:
                return new zz0(mt1.b((st1) this.f10641c), mt1.b((st1) this.f10642d), (ExecutorService) ((ot1) this.f10643e).f11405a, mt1.b((mt1) this.f10640b));
            default:
                mt1 mt1Var = (mt1) this.f10642d;
                mt1 mt1Var2 = (mt1) this.f10641c;
                jt1 jt1VarB = mt1.b((mt1) this.f10640b);
                jt1 jt1VarB2 = mt1.b(mt1Var2);
                jt1 jt1VarB3 = mt1.b(mt1Var);
                bz0 bz0Var = (bz0) this.f10643e.zzb();
                return new z11(jt1VarB, jt1VarB2, jt1VarB3, bz0Var.a0().z(), bz0Var.a0().C(), bz0Var.T(), bz0Var.m0());
        }
    }

    public mm(y50 y50Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f10639a = 4;
        this.f10643e = y50Var;
        this.f10640b = mt1Var;
        this.f10641c = mt1Var2;
        this.f10642d = mt1Var3;
    }

    public mm(mt1 mt1Var, i20 i20Var, e20 e20Var, mt1 mt1Var2) {
        this.f10639a = 16;
        this.f10640b = mt1Var;
        this.f10642d = i20Var;
        this.f10643e = e20Var;
        this.f10641c = mt1Var2;
    }

    public mm(mt1 mt1Var, wa0 wa0Var, mt1 mt1Var2, xa0 xa0Var) {
        this.f10639a = 7;
        this.f10641c = mt1Var;
        this.f10642d = wa0Var;
        this.f10640b = mt1Var2;
        this.f10643e = xa0Var;
    }

    public /* synthetic */ mm(nt1 nt1Var, mt1 mt1Var, rt1 rt1Var, mt1 mt1Var2, int i4) {
        this.f10639a = i4;
        this.f10642d = nt1Var;
        this.f10640b = mt1Var;
        this.f10643e = rt1Var;
        this.f10641c = mt1Var2;
    }

    public /* synthetic */ mm(rt1 rt1Var, rt1 rt1Var2, nt1 nt1Var, mt1 mt1Var, int i4) {
        this.f10639a = i4;
        this.f10641c = rt1Var;
        this.f10642d = rt1Var2;
        this.f10643e = nt1Var;
        this.f10640b = mt1Var;
    }

    public /* synthetic */ mm(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, rt1 rt1Var4, int i4) {
        this.f10639a = i4;
        this.f10640b = rt1Var;
        this.f10641c = rt1Var2;
        this.f10642d = rt1Var3;
        this.f10643e = rt1Var4;
    }
}
