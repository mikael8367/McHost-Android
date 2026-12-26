package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kn0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f9873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f9874c;

    public kn0(mt1 mt1Var, j70 j70Var) {
        this.f9872a = 15;
        this.f9873b = mt1Var;
        this.f9874c = j70Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x01fc  */
    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Object c71Var;
        int i4 = this.f9872a;
        rt1 rt1Var = this.f9873b;
        rt1 rt1Var2 = this.f9874c;
        switch (i4) {
            case 0:
                return new fm0(((ah0) rt1Var2).a(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15072ke)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 1:
                return new fm0(((lk0) rt1Var2).a(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15106me)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 2:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new fm0(new pm0(jyVar, ((e20) ((j30) rt1Var2).f9262b).a(), 0), ((Integer) v7.r.f34166e.f34169c.a(yl.f15238ue)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 3:
                return new fm0(new am0((jp0) ((hf0) rt1Var2).f8629b.f11405a, 3), ((Integer) v7.r.f34166e.f34169c.a(yl.f14992fe)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 4:
                return new fm0(((e60) rt1Var2).a(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15122ne)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 5:
                Context contextA = ((e20) ((mn0) rt1Var2).f10657b).a();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new fm0(new pm0(contextA, jyVar2, 3), ((Integer) v7.r.f34166e.f34169c.a(yl.f14975ee)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 6:
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                pm0 pm0Var = new pm0(jyVar3, ((e20) ((mn0) rt1Var2).f10657b).a(), 4);
                Context contextA2 = ((e20) rt1Var).a();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.hd)).booleanValue()) {
                    z7.d0 d0Var = u7.k.C.f33309c;
                    if (z7.d0.d(contextA2)) {
                        int i10 = b71.f6498c;
                        c71Var = new c71(pm0Var);
                    } else {
                        int i11 = b71.f6498c;
                        c71Var = x71.F;
                    }
                } else {
                    int i12 = b71.f6498c;
                    c71Var = x71.F;
                }
                nn1.c(c71Var);
                return c71Var;
            case 7:
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new fm0(new hm0(jyVar4, ((td0) rt1Var2).f13210b.a(), 1), ((Integer) v7.r.f34166e.f34169c.a(yl.re)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 8:
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new fm0(new rm0(3, jyVar5, (gg0) ((mn0) rt1Var2).f10657b.zzb()), ((Integer) v7.r.f34166e.f34169c.a(yl.f14939ce)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 9:
                return new fm0(new am0((gq0) ((mn0) rt1Var2).f10657b.zzb(), 4), ((Integer) v7.r.f34166e.f34169c.a(yl.f15206se)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 10:
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                return new fm0(new gn0(((e20) ((mn0) rt1Var2).f10657b).a(), jyVar6), ((Integer) v7.r.f34166e.f34169c.a(yl.Zd)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 11:
                jy jyVar7 = ky.f9963a;
                nn1.c(jyVar7);
                return new fm0(new rm0(4, jyVar7, (df0) ((mn0) rt1Var2).f10657b.zzb()), ((Integer) v7.r.f34166e.f34169c.a(yl.f14921be)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 12:
                return new fm0(((e60) rt1Var2).b(), ((Integer) v7.r.f34166e.f34169c.a(yl.Xd)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 13:
                d50 d50Var = (d50) rt1Var2;
                kx kxVar = (kx) d50Var.f7146b.zzb();
                jy jyVar8 = ky.f9963a;
                nn1.c(jyVar8);
                return new fm0(new jm0(3, kxVar, jyVar8, ((e20) d50Var.f7147c).a()), ((Integer) v7.r.f34166e.f34169c.a(yl.Wd)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 14:
                jy jyVar9 = ky.f9963a;
                nn1.c(jyVar9);
                return new fm0(new pm0(jyVar9, ((e20) ((mn0) rt1Var2).f10657b).a(), 5), ((Integer) v7.r.f34166e.f34169c.a(yl.Ud)).intValue(), (ScheduledExecutorService) rt1Var.zzb());
            case 15:
                jy jyVar10 = ky.f9963a;
                nn1.c(jyVar10);
                return new es0(jyVar10, (ScheduledExecutorService) rt1Var.zzb(), new ds0(((j70) rt1Var2).f9311b.zzb()));
            default:
                return new p31((v31) ((mt1) rt1Var2).zzb(), ((st1) rt1Var).zzb());
        }
    }

    public /* synthetic */ kn0(rt1 rt1Var, rt1 rt1Var2, int i4) {
        this.f9872a = i4;
        this.f9874c = rt1Var;
        this.f9873b = rt1Var2;
    }
}
