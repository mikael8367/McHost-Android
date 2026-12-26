package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7159a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f7160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f7161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f7162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f7163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f7164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f7165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f7166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rt1 f7167i;
    public final rt1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rt1 f7168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final rt1 f7169l;

    public d60(x40 x40Var, g70 g70Var, mt1 mt1Var, ox oxVar, ok0 ok0Var, mt1 mt1Var2, ot1 ot1Var, ox oxVar2, d60 d60Var, ox oxVar3, mt1 mt1Var3) {
        this.f7163e = x40Var;
        this.f7164f = g70Var;
        this.f7160b = mt1Var;
        this.f7165g = oxVar;
        this.f7166h = ok0Var;
        this.f7161c = mt1Var2;
        this.f7167i = ot1Var;
        this.j = oxVar2;
        this.f7168k = d60Var;
        this.f7169l = oxVar3;
        this.f7162d = mt1Var3;
    }

    public ib a() {
        return new ib(((y50) this.f7163e).b(), ((y50) this.f7164f).a(), (w70) this.f7160b.zzb(), (a80) this.f7165g.zzb(), ((i90) this.f7166h).f8956a.f8234o, ((j50) this.f7167i).a(), (t80) this.f7161c.zzb(), new c80(((j70) this.j).f9311b.zzb()), (q90) this.f7162d.zzb(), (u60) ((mt1) this.f7168k).zzb(), (df0) this.f7169l.zzb());
    }

    public b70 b() {
        es0 es0Var = (es0) this.f7160b.zzb();
        a8.a aVarA = ((k20) this.f7163e).a();
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f7165g.zzb();
        String packageName = ((e20) ((j30) this.f7166h).f9262b).a().getPackageName();
        nn1.c(packageName);
        ul ulVar = yl.f14888a;
        return new b70(es0Var, aVarA, applicationInfo, packageName, v7.r.f34166e.f34167a.w(), (PackageInfo) this.f7167i.zzb(), mt1.b(this.f7161c), ((b20) this.j).zzb(), (String) this.f7162d.zzb(), ((we0) this.f7168k).a(), ((g70) this.f7164f).a(), (d90) ((mt1) this.f7169l).zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7159a) {
            case 0:
                ch0 ch0VarB = ((x40) this.f7163e).b();
                rq0 rq0VarA = ((g70) this.f7164f).a();
                es0 es0Var = (es0) this.f7160b.zzb();
                ox oxVar = (ox) this.f7165g;
                com.google.android.gms.common.api.internal.n nVar = new com.google.android.gms.common.api.internal.n(((pt1) oxVar.f11422b).zzb(), ((pt1) oxVar.f11423c).zzb());
                nk0 nk0VarA = ((ok0) this.f7166h).a();
                b90 b90Var = (b90) this.f7161c.zzb();
                nq0 nq0Var = (nq0) ((ot1) this.f7167i).f11405a;
                ox oxVar2 = (ox) this.j;
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                zq0 zq0Var = new zq0(17, jyVar, ((j30) oxVar2.f11422b).a(), mt1.b((x30) oxVar2.f11423c));
                b70 b70VarB = ((d60) this.f7168k).b();
                nn1.c(jyVar);
                ox oxVar3 = (ox) this.f7169l;
                Map map = ((qt1) oxVar3.f11422b).f10312a;
                nn1.c(jyVar);
                return new c60(ch0VarB, rq0VarA, es0Var, nVar, nk0VarA, b90Var, nq0Var, zq0Var, b70VarB, jyVar, new lh0(map, jyVar, new q80(((j70) oxVar3.f11423c).f9311b.zzb())), (aj0) this.f7162d.zzb());
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return new gc0((rs) ((hc0) this.f7163e).f8610b.f15754d, (ss) ((hc0) this.f7165g).f8610b.f15753c, (us) ((hc0) this.f7166h).f8610b.f15752b, (s70) this.f7160b.zzb(), (l80) this.f7161c.zzb(), (i70) this.f7162d.zzb(), (u90) ((mt1) this.f7167i).zzb(), (Context) this.j.zzb(), ((y50) this.f7168k).a(), ((k20) this.f7169l).a(), ((g70) this.f7164f).a());
            case 4:
                return new xc0(((g70) this.f7164f).a(), (Executor) this.f7163e.zzb(), (yd0) this.f7160b.zzb(), (Context) this.f7161c.zzb(), (se0) this.f7165g.zzb(), (wt0) this.f7166h.zzb(), (ji0) this.f7167i.zzb(), (nd0) this.f7162d.zzb(), (qe0) ((mt1) this.j).zzb(), (df0) this.f7168k.zzb(), (t60) this.f7169l.zzb());
            case 5:
                Context context = (Context) this.f7160b.zzb();
                qf qfVar = (qf) this.f7163e.zzb();
                nm nmVar = (nm) this.f7161c.zzb();
                a8.a aVarA = ((k20) this.f7164f).a();
                mr mrVar = ((d30) this.f7165g).f7121a;
                return new yd0(context, qfVar, nmVar, aVarA, d30.a(), (pj) this.f7162d.zzb(), (o80) ((nt1) this.f7166h).zzb(), (oi0) this.f7167i.zzb(), (tq0) this.j.zzb(), (se0) this.f7168k.zzb(), (s10) this.f7169l.zzb());
            default:
                return new rk0((i70) this.f7160b.zzb(), (u90) this.f7161c.zzb(), (s70) this.f7162d.zzb(), (y70) ((mt1) this.f7163e).zzb(), (a80) ((mt1) this.f7164f).zzb(), (q70) ((mt1) this.f7165g).zzb(), (z80) this.f7166h.zzb(), (ca0) ((mt1) this.f7167i).zzb(), (i80) ((mt1) this.j).zzb(), (y90) ((mt1) this.f7168k).zzb(), (w80) ((mt1) this.f7169l).zzb());
        }
    }

    public d60(y50 y50Var, y50 y50Var2, mt1 mt1Var, rt1 rt1Var, i90 i90Var, j50 j50Var, mt1 mt1Var2, j70 j70Var, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5) {
        this.f7163e = y50Var;
        this.f7164f = y50Var2;
        this.f7160b = mt1Var;
        this.f7165g = rt1Var;
        this.f7166h = i90Var;
        this.f7167i = j50Var;
        this.f7161c = mt1Var2;
        this.j = j70Var;
        this.f7162d = mt1Var3;
        this.f7168k = mt1Var4;
        this.f7169l = mt1Var5;
    }

    public d60(g70 g70Var, rt1 rt1Var, mt1 mt1Var, mt1 mt1Var2, rt1 rt1Var2, rt1 rt1Var3, rt1 rt1Var4, mt1 mt1Var3, mt1 mt1Var4, rt1 rt1Var5, rt1 rt1Var6) {
        this.f7164f = g70Var;
        this.f7163e = rt1Var;
        this.f7160b = mt1Var;
        this.f7161c = mt1Var2;
        this.f7165g = rt1Var2;
        this.f7166h = rt1Var3;
        this.f7167i = rt1Var4;
        this.f7162d = mt1Var3;
        this.j = mt1Var4;
        this.f7168k = rt1Var5;
        this.f7169l = rt1Var6;
    }

    public d60(hc0 hc0Var, hc0 hc0Var2, hc0 hc0Var3, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, y50 y50Var, k20 k20Var, g70 g70Var) {
        this.f7163e = hc0Var;
        this.f7165g = hc0Var2;
        this.f7166h = hc0Var3;
        this.f7160b = mt1Var;
        this.f7161c = mt1Var2;
        this.f7162d = mt1Var3;
        this.f7167i = mt1Var4;
        this.j = mt1Var5;
        this.f7168k = y50Var;
        this.f7169l = k20Var;
        this.f7164f = g70Var;
    }

    public d60(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, mt1 mt1Var6, mt1 mt1Var7, mt1 mt1Var8, mt1 mt1Var9, mt1 mt1Var10, mt1 mt1Var11) {
        this.f7160b = mt1Var;
        this.f7161c = mt1Var2;
        this.f7162d = mt1Var3;
        this.f7163e = mt1Var4;
        this.f7164f = mt1Var5;
        this.f7165g = mt1Var6;
        this.f7166h = mt1Var7;
        this.f7167i = mt1Var8;
        this.j = mt1Var9;
        this.f7168k = mt1Var10;
        this.f7169l = mt1Var11;
    }

    public d60(mt1 mt1Var, rt1 rt1Var, mt1 mt1Var2, rt1 rt1Var2, rt1 rt1Var3, mt1 mt1Var3, nt1 nt1Var, rt1 rt1Var4, rt1 rt1Var5, rt1 rt1Var6, rt1 rt1Var7) {
        this.f7160b = mt1Var;
        this.f7163e = rt1Var;
        this.f7161c = mt1Var2;
        this.f7164f = rt1Var2;
        this.f7165g = rt1Var3;
        this.f7162d = mt1Var3;
        this.f7166h = nt1Var;
        this.f7167i = rt1Var4;
        this.j = rt1Var5;
        this.f7168k = rt1Var6;
        this.f7169l = rt1Var7;
    }

    public d60(mt1 mt1Var, rt1 rt1Var, rt1 rt1Var2, j30 j30Var, rt1 rt1Var3, mt1 mt1Var2, rt1 rt1Var4, mt1 mt1Var3, we0 we0Var, g70 g70Var, mt1 mt1Var4) {
        this.f7160b = mt1Var;
        this.f7163e = rt1Var;
        this.f7165g = rt1Var2;
        this.f7166h = j30Var;
        this.f7167i = rt1Var3;
        this.f7161c = mt1Var2;
        this.j = rt1Var4;
        this.f7162d = mt1Var3;
        this.f7168k = we0Var;
        this.f7164f = g70Var;
        this.f7169l = mt1Var4;
    }
}
