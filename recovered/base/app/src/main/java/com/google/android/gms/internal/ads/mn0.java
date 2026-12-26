package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mn0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public rt1 f10657b;

    public /* synthetic */ mn0() {
        this.f10656a = 19;
    }

    public static void a(mn0 mn0Var, rt1 rt1Var) {
        if (mn0Var.f10657b != null) {
            throw new IllegalStateException();
        }
        mn0Var.f10657b = rt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Object c71Var;
        switch (this.f10656a) {
            case 0:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                gn0 gn0Var = new gn0(jyVar, 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f10657b.zzb();
                ul ulVar = yl.f15114n5;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    fm0 fm0Var = new fm0(gn0Var, ((Integer) rVar.f34169c.a(yl.f15130o5)).intValue(), scheduledExecutorService);
                    int i4 = b71.f6498c;
                    c71Var = new c71(fm0Var);
                } else {
                    int i10 = b71.f6498c;
                    c71Var = x71.F;
                }
                nn1.c(c71Var);
                return c71Var;
            case 1:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new fm0(new gn0(jyVar2, 1), ((Integer) v7.r.f34166e.f34169c.a(yl.f14957de)).intValue(), (ScheduledExecutorService) this.f10657b.zzb());
            case 2:
                Context contextA = ((e20) this.f10657b).a();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new pm0(contextA, jyVar3, 3);
            case 3:
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new pm0(jyVar4, ((e20) this.f10657b).a(), 4);
            case 4:
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new rm0(3, jyVar5, (gg0) this.f10657b.zzb());
            case 5:
                return new am0((gq0) this.f10657b.zzb(), 4);
            case 6:
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                return new gn0(((e20) this.f10657b).a(), jyVar6);
            case 7:
                jy jyVar7 = ky.f9963a;
                nn1.c(jyVar7);
                return new rm0(4, jyVar7, (df0) this.f10657b.zzb());
            case 8:
                jy jyVar8 = ky.f9963a;
                nn1.c(jyVar8);
                return new pm0(jyVar8, ((e20) this.f10657b).a(), 5);
            case 9:
                jy jyVar9 = ky.f9963a;
                nn1.c(jyVar9);
                ((e20) this.f10657b).a();
                return new gn0(jyVar9, 4);
            case 10:
                return new bp0((er0) this.f10657b.zzb());
            case 11:
                return new yp0((er0) this.f10657b.zzb());
            case 12:
                return new qs0((rs0) this.f10657b.zzb());
            case 13:
                return new qs0((rs0) this.f10657b.zzb());
            case 14:
                return new File(new File((File) this.f10657b.zzb(), "drgd"), "pcam.jar.tmp");
            case 15:
                return new File(new File((File) this.f10657b.zzb(), "ocs"), "pmtd");
            case 16:
                return new File(new File((File) this.f10657b.zzb(), "ocs"), "pcbc");
            case 17:
                return new File(new File((File) this.f10657b.zzb(), "ocs"), "pcam.jar");
            case 18:
                return new o31((a41) this.f10657b.zzb());
            default:
                rt1 rt1Var = this.f10657b;
                if (rt1Var != null) {
                    return rt1Var.zzb();
                }
                throw new IllegalStateException();
        }
    }

    public /* synthetic */ mn0(rt1 rt1Var, int i4) {
        this.f10656a = i4;
        this.f10657b = rt1Var;
    }
}
