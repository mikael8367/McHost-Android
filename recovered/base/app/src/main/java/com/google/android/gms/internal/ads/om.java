package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class om implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f11360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f11361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f11362d;

    public /* synthetic */ om(mt1 mt1Var, Object obj, rt1 rt1Var, int i4) {
        this.f11359a = i4;
        this.f11360b = mt1Var;
        this.f11361c = (rt1) obj;
        this.f11362d = rt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f11359a) {
            case 0:
                ((e20) this.f11361c).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f11362d.zzb();
                return new nm(scheduledExecutorService);
            case 1:
                return new oe0((qe0) this.f11360b.zzb(), (xe0) this.f11361c.zzb(), ((e20) this.f11362d).a());
            case 2:
                Context context = (Context) this.f11361c.zzb();
                return new l21(context, context.getSharedPreferences("pcvmspf2", 0), mt1.b(this.f11360b), (a41) this.f11362d.zzb());
            case 3:
                return new f31((l21) this.f11360b.zzb(), (ExecutorService) this.f11361c.zzb(), (a41) this.f11362d.zzb());
            case 4:
                File file = (File) this.f11360b.zzb();
                wz0 wz0Var = (wz0) this.f11361c.zzb();
                final a41 a41Var = (a41) this.f11362d.zzb();
                h01 h01VarG = h01.G();
                final int i4 = 2;
                y41 y41Var = new y41() { // from class: com.google.android.gms.internal.ads.j31
                    @Override // com.google.android.gms.internal.ads.y41
                    public final /* synthetic */ Object apply(Object obj) {
                        Throwable th2 = (Throwable) obj;
                        switch (i4) {
                            case 0:
                                a41Var.d(20310, th2);
                                return new byte[0];
                            case 1:
                                a41Var.d(20309, th2);
                                return new byte[0];
                            default:
                                a41Var.d(20308, th2);
                                return h01.G();
                        }
                    }
                };
                wz0Var.getClass();
                return new vz0(file, wz0Var.f14365a, new fl0(h01VarG, 10), y41Var);
            case 5:
                File file2 = (File) this.f11360b.zzb();
                wz0 wz0Var2 = (wz0) this.f11361c.zzb();
                final a41 a41Var2 = (a41) this.f11362d.zzb();
                final int i10 = 0;
                y41 y41Var2 = new y41() { // from class: com.google.android.gms.internal.ads.j31
                    @Override // com.google.android.gms.internal.ads.y41
                    public final /* synthetic */ Object apply(Object obj) {
                        Throwable th2 = (Throwable) obj;
                        switch (i10) {
                            case 0:
                                a41Var2.d(20310, th2);
                                return new byte[0];
                            case 1:
                                a41Var2.d(20309, th2);
                                return new byte[0];
                            default:
                                a41Var2.d(20308, th2);
                                return h01.G();
                        }
                    }
                };
                wz0Var2.getClass();
                return new vz0(file2, wz0Var2.f14365a, new ps0(new byte[0], 4), y41Var2);
            default:
                File file3 = (File) this.f11360b.zzb();
                wz0 wz0Var3 = (wz0) this.f11361c.zzb();
                final a41 a41Var3 = (a41) this.f11362d.zzb();
                final int i11 = 1;
                y41 y41Var3 = new y41() { // from class: com.google.android.gms.internal.ads.j31
                    @Override // com.google.android.gms.internal.ads.y41
                    public final /* synthetic */ Object apply(Object obj) {
                        Throwable th2 = (Throwable) obj;
                        switch (i11) {
                            case 0:
                                a41Var3.d(20310, th2);
                                return new byte[0];
                            case 1:
                                a41Var3.d(20309, th2);
                                return new byte[0];
                            default:
                                a41Var3.d(20308, th2);
                                return h01.G();
                        }
                    }
                };
                wz0Var3.getClass();
                return new vz0(file3, wz0Var3.f14365a, new ps0(new byte[0], 4), y41Var3);
        }
    }

    public om(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2) {
        this.f11359a = 2;
        this.f11361c = ot1Var;
        this.f11360b = mt1Var;
        this.f11362d = mt1Var2;
    }

    public om(rt1 rt1Var, rt1 rt1Var2, mt1 mt1Var) {
        this.f11359a = 0;
        this.f11361c = rt1Var;
        this.f11362d = rt1Var2;
        this.f11360b = mt1Var;
    }
}
