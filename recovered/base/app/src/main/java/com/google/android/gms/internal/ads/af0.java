package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class af0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f6209b;

    public /* synthetic */ af0(mt1 mt1Var, int i4) {
        this.f6208a = i4;
        this.f6209b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f6208a) {
            case 0:
                bf0 bf0Var = (bf0) this.f6209b.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                Set setJ = o90.j(bf0Var, jyVar);
                nn1.c(setJ);
                return setJ;
            case 1:
                yf0 yf0Var = (yf0) this.f6209b.zzb();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new s90(yf0Var, jyVar2);
            case 2:
                yf0 yf0Var2 = (yf0) this.f6209b.zzb();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new s90(yf0Var2, jyVar3);
            case 3:
                yf0 yf0Var3 = (yf0) this.f6209b.zzb();
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new s90(yf0Var3, jyVar4);
            case 4:
                return new s90((vg0) this.f6209b.zzb(), ky.f9970h);
            case 5:
                return new s90((vg0) this.f6209b.zzb(), ky.f9970h);
            case 6:
                return new s90((vg0) this.f6209b.zzb(), ky.f9970h);
            case 7:
                Context context = (Context) this.f6209b.zzb();
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new dh0(context, jyVar5, 0);
            case 8:
                ci0 ci0Var = (ci0) this.f6209b.zzb();
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                return new s90(ci0Var, jyVar6);
            case 9:
                ci0 ci0Var2 = (ci0) this.f6209b.zzb();
                jy jyVar7 = ky.f9963a;
                nn1.c(jyVar7);
                return new s90(ci0Var2, jyVar7);
            case 10:
                return new am0((String) this.f6209b.zzb(), 6);
            case 11:
                return new tq0((qf) this.f6209b.zzb());
            case 12:
                return new s90((dr0) this.f6209b.zzb(), ky.f9970h);
            case 13:
                ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, (ThreadFactory) this.f6209b.zzb()));
                nn1.c(scheduledExecutorServiceUnconfigurableScheduledExecutorService);
                return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
            case 14:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f6209b.zzb();
                jy jyVar8 = ky.f9963a;
                nn1.c(jyVar8);
                return new yr0(scheduledExecutorService, jyVar8);
            case 15:
                return new ut0((ji0) this.f6209b.zzb());
            case 16:
                return new u01((a41) this.f6209b.zzb());
            default:
                return new w31();
        }
    }
}
