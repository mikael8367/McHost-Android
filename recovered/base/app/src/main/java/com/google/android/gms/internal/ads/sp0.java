package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sp0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f12896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f12897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f12898d;

    public /* synthetic */ sp0(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, int i4) {
        this.f12895a = i4;
        this.f12896b = ot1Var;
        this.f12897c = mt1Var;
        this.f12898d = mt1Var2;
    }

    public rp0 a() {
        ay ayVarN;
        ay ayVarN2;
        switch (this.f12895a) {
            case 0:
                Context context = (Context) this.f12896b.f11405a;
                er0 er0Var = (er0) this.f12897c.zzb();
                pr0 pr0Var = (pr0) this.f12898d.zzb();
                ul ulVar = yl.f15314z7;
                v7.r rVar = v7.r.f34166e;
                if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    z7.b0 b0VarG = u7.k.C.f33314h.g();
                    synchronized (b0VarG.f36945a) {
                        ayVarN = b0VarG.f36957n;
                        break;
                    }
                } else {
                    ayVarN = u7.k.C.f33314h.g().n();
                }
                boolean z2 = false;
                if (ayVarN != null && ayVarN.j) {
                    z2 = true;
                }
                if (((Integer) rVar.f34169c.a(yl.P7)).intValue() > 0) {
                    if (!((Boolean) rVar.f34169c.a(yl.f15297y7)).booleanValue() || z2) {
                        or0 or0VarA = pr0Var.a(ir0.f9143c, context, er0Var, new tk0(new vf(28), 3));
                        u50 u50Var = new u50(new ry0(28, false), 9);
                        zq0 zq0Var = or0VarA.f11388a;
                        jy jyVar = ky.f9963a;
                        return new fj(u50Var, new zq0(zq0Var, jyVar), or0VarA.f11389b, ((jr0) zq0Var.f15753c).C, jyVar);
                    }
                }
                return new ry0(28, false);
            default:
                Context context2 = (Context) this.f12896b.f11405a;
                er0 er0Var2 = (er0) this.f12897c.zzb();
                pr0 pr0Var2 = (pr0) this.f12898d.zzb();
                ul ulVar2 = yl.f15314z7;
                v7.r rVar2 = v7.r.f34166e;
                if (!((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                    z7.b0 b0VarG2 = u7.k.C.f33314h.g();
                    synchronized (b0VarG2.f36945a) {
                        ayVarN2 = b0VarG2.f36957n;
                        break;
                    }
                } else {
                    ayVarN2 = u7.k.C.f33314h.g().n();
                }
                boolean z8 = false;
                if (ayVarN2 != null && ayVarN2.j) {
                    z8 = true;
                }
                if (((Integer) rVar2.f34169c.a(yl.B7)).intValue() > 0) {
                    if (!((Boolean) rVar2.f34169c.a(yl.f15297y7)).booleanValue() || z8) {
                        or0 or0VarA2 = pr0Var2.a(ir0.f9141a, context2, er0Var2, new tk0(new vf(28), 3));
                        u50 u50Var2 = new u50(new ry0(28, false), 9);
                        zq0 zq0Var2 = or0VarA2.f11388a;
                        jy jyVar2 = ky.f9963a;
                        return new fj(u50Var2, new zq0(zq0Var2, jyVar2), or0VarA2.f11389b, ((jr0) zq0Var2.f15753c).C, jyVar2);
                    }
                }
                return new ry0(28, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f12895a) {
            case 0:
                return a();
            case 1:
                return a();
            case 2:
                return new p11("wZmsDxUwnWOYfEC6IybPugMC/+F8MJaGF4Dq7bWHWWfeEwGSZNHRv1ZpVdsal+NX", "S5hQu2fMXVVHeAr+s6ADiWuGqeaYSIiJFoJ3EF3pgvI=", (zd) this.f12896b.f11405a, (e11) this.f12897c.zzb(), ((a41) this.f12898d.zzb()).a(114), 1);
            default:
                return new p11("LXIDgMfeh3+UOXhzmzLmwkJBUBGavR+AsKDT2XwHvEs1doOw2Z2p5cZZXp5LNMS5", "R2vl1McChzN/9BEn0vDdRqQYfltFnMCieXe/zKShTTE=", (zd) this.f12896b.f11405a, (e11) this.f12897c.zzb(), ((a41) this.f12898d.zzb()).a(117), 0);
        }
    }
}
