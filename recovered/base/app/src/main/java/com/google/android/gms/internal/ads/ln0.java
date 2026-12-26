package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ln0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f10281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f10283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f10284e;

    public /* synthetic */ ln0(nt1 nt1Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, int i4) {
        this.f10280a = i4;
        this.f10281b = nt1Var;
        this.f10282c = mt1Var;
        this.f10283d = mt1Var2;
        this.f10284e = mt1Var3;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10280a) {
            case 0:
                rm0 rm0VarZzb = ((sm0) this.f10281b).zzb();
                fn0 fn0Var = (fn0) this.f10282c.zzb();
                List list = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f10284e.zzb();
                if (list.contains("10")) {
                    return new fm0(fn0Var, ((Integer) v7.r.f34166e.f34169c.a(yl.Yd)).intValue(), scheduledExecutorService);
                }
                return new fm0(rm0VarZzb, ((Integer) v7.r.f34166e.f34169c.a(yl.Yd)).intValue(), scheduledExecutorService);
            case 1:
                rm0 rm0VarZzb2 = ((ym0) this.f10281b).zzb();
                fn0 fn0Var2 = (fn0) this.f10282c.zzb();
                List list2 = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.f10284e.zzb();
                if (list2.contains("54")) {
                    return new fm0(fn0Var2, ((Integer) v7.r.f34166e.f34169c.a(yl.f15040ie)).intValue(), scheduledExecutorService2);
                }
                return new fm0(rm0VarZzb2, ((Integer) v7.r.f34166e.f34169c.a(yl.f15040ie)).intValue(), scheduledExecutorService2);
            case 2:
                pm0 pm0VarZzb = ((an0) this.f10281b).zzb();
                fn0 fn0Var3 = (fn0) this.f10282c.zzb();
                List list3 = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) this.f10284e.zzb();
                if (list3.contains("13")) {
                    return new fm0(fn0Var3, ((Integer) v7.r.f34166e.f34169c.a(yl.f15023he)).intValue(), scheduledExecutorService3);
                }
                return new fm0(pm0VarZzb, ((Integer) v7.r.f34166e.f34169c.a(yl.f15023he)).intValue(), scheduledExecutorService3);
            case 3:
                rm0 rm0VarZzb3 = ((qn0) this.f10281b).zzb();
                fn0 fn0Var4 = (fn0) this.f10282c.zzb();
                List list4 = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService4 = (ScheduledExecutorService) this.f10284e.zzb();
                if (list4.contains("60")) {
                    return new fm0(fn0Var4, ((Integer) v7.r.f34166e.f34169c.a(yl.Ie)).intValue(), scheduledExecutorService4);
                }
                return new fm0(rm0VarZzb3, ((Integer) v7.r.f34166e.f34169c.a(yl.Ie)).intValue(), scheduledExecutorService4);
            case 4:
                dm0 dm0VarZzb = ((eo0) this.f10281b).zzb();
                fn0 fn0Var5 = (fn0) this.f10282c.zzb();
                List list5 = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService5 = (ScheduledExecutorService) this.f10284e.zzb();
                if (list5.contains("35")) {
                    return new fm0(fn0Var5, ((Integer) v7.r.f34166e.f34169c.a(yl.Vd)).intValue(), scheduledExecutorService5);
                }
                return new fm0(dm0VarZzb, ((Integer) v7.r.f34166e.f34169c.a(yl.Vd)).intValue(), scheduledExecutorService5);
            default:
                pm0 pm0VarZzb2 = ((mo0) this.f10281b).zzb();
                fn0 fn0Var6 = (fn0) this.f10282c.zzb();
                List list6 = (List) this.f10283d.zzb();
                ScheduledExecutorService scheduledExecutorService6 = (ScheduledExecutorService) this.f10284e.zzb();
                if (list6.contains("39")) {
                    return new fm0(fn0Var6, ((Integer) v7.r.f34166e.f34169c.a(yl.Sd)).intValue(), scheduledExecutorService6);
                }
                return new fm0(pm0VarZzb2, ((Integer) v7.r.f34166e.f34169c.a(yl.Sd)).intValue(), scheduledExecutorService6);
        }
    }
}
