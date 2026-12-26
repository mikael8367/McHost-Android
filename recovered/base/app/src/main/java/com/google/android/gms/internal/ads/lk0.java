package com.google.android.gms.internal.ads;

import android.content.Context;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lk0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f10243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f10245d;

    public /* synthetic */ lk0(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, int i4) {
        this.f10242a = i4;
        this.f10243b = rt1Var;
        this.f10244c = rt1Var2;
        this.f10245d = rt1Var3;
    }

    public dm0 a() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(jyVar, (ge0) this.f10243b.zzb(), (sf0) this.f10244c.zzb(), (om0) this.f10245d.zzb(), 2);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10242a) {
            case 0:
                return new zq0(25, (yq0) this.f10243b.zzb(), (fe0) this.f10244c.zzb(), (se0) this.f10245d.zzb());
            case 1:
                return a();
            case 2:
                Context contextA = ((e20) this.f10243b).a();
                ey eyVar = (ey) this.f10244c.zzb();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f10245d.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new tm0(contextA, eyVar, scheduledExecutorService, jyVar);
            case 3:
                Object am0Var = new am0(((e20) ((cm0) this.f10243b).f6919a).a(), 0);
                fn0 fn0Var = (fn0) this.f10244c.zzb();
                if (true == ((List) this.f10245d.zzb()).contains(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION)) {
                    am0Var = fn0Var;
                }
                nn1.c(am0Var);
                return am0Var;
            case 4:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                gn0 gn0Var = new gn0(jyVar2, 2);
                fn0 fn0Var2 = (fn0) this.f10243b.zzb();
                List list = (List) this.f10244c.zzb();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.f10245d.zzb();
                if (list.contains("24")) {
                    return new fm0(fn0Var2, ((Integer) v7.r.f34166e.f34169c.a(yl.f14903ae)).intValue(), scheduledExecutorService2);
                }
                return new fm0(gn0Var, ((Integer) v7.r.f34166e.f34169c.a(yl.f14903ae)).intValue(), scheduledExecutorService2);
            case 5:
                Object objZzb = ((xn0) this.f10243b).zzb();
                fn0 fn0Var3 = (fn0) this.f10244c.zzb();
                if (true == ((List) this.f10245d.zzb()).contains("29")) {
                    objZzb = fn0Var3;
                }
                nn1.c(objZzb);
                return objZzb;
            case 6:
                return new k21((Context) this.f10243b.zzb(), (bz0) this.f10244c.zzb(), (p31) this.f10245d.zzb());
            case 7:
                return new j21((Context) this.f10243b.zzb(), (ExecutorService) this.f10244c.zzb(), (a01) this.f10245d.zzb());
            default:
                return new n31((a41) this.f10244c.zzb(), ((bz0) this.f10245d.zzb()).a0().A());
        }
    }
}
