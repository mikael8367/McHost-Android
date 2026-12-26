package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f7146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f7147c;

    public /* synthetic */ d50(rt1 rt1Var, rt1 rt1Var2, int i4) {
        this.f7145a = i4;
        this.f7146b = rt1Var;
        this.f7147c = rt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7145a) {
            case 0:
                return new ix(((e20) this.f7146b).a(), ((g70) this.f7147c).a().f12493g);
            case 1:
                return new g60((j60) this.f7146b.zzb(), ((g70) this.f7147c).a());
            case 2:
                return new ix(((e20) this.f7146b).a(), ((g70) this.f7147c).a().f12493g);
            case 3:
                z7.r rVar = (z7.r) this.f7146b.zzb();
                b9.a aVar = (b9.a) this.f7147c.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new kc0(rVar, aVar, jyVar);
            case 4:
                return new bf0((ze0) this.f7146b.zzb(), (q20) this.f7147c.zzb());
            case 5:
                return new vg0(((e20) this.f7146b).a(), (se0) this.f7147c.zzb());
            case 6:
                return new kh0(((e20) this.f7146b).a(), (kx) this.f7147c.zzb());
            case 7:
                return new fm0((fn0) this.f7146b.zzb(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15008ge)).intValue(), (ScheduledExecutorService) this.f7147c.zzb());
            case 8:
                return new fm0((fn0) this.f7146b.zzb(), ((Integer) v7.r.f34166e.f34169c.a(yl.Td)).intValue(), (ScheduledExecutorService) this.f7147c.zzb());
            case 9:
                kx kxVar = (kx) this.f7146b.zzb();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new jm0(3, kxVar, jyVar2, ((e20) this.f7147c).a());
            case 10:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f7146b.zzb();
                ((e20) this.f7147c).a();
                return new am0(scheduledExecutorService, 7);
            case 11:
                return new dr0(((e20) this.f7146b).a(), ((l20) this.f7147c).zzb());
            case 12:
                return new hs0(((e20) this.f7146b).a(), (qs0) this.f7147c.zzb());
            default:
                return new k31((ExecutorService) this.f7146b.zzb(), (a41) this.f7147c.zzb());
        }
    }
}
