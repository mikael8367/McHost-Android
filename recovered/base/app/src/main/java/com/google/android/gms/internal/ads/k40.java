package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f9670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f9671c;

    public /* synthetic */ k40(mt1 mt1Var, rt1 rt1Var, int i4) {
        this.f9669a = i4;
        this.f9671c = mt1Var;
        this.f9670b = rt1Var;
    }

    public sk0 a() {
        return new sk0((hl0) this.f9671c.zzb(), (ge0) this.f9670b.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f9669a) {
            case 0:
                return new j40(((e20) this.f9670b).a(), (ci) this.f9671c.zzb());
            case 1:
                return new f60((b9.a) this.f9670b.zzb(), (zx) this.f9671c.zzb());
            case 2:
                return new u7.a((Context) this.f9670b.zzb(), (bx) this.f9671c.zzb());
            case 3:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 4:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 5:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 6:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 7:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 8:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 9:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 10:
                return new s90((t80) this.f9671c.zzb(), (Executor) this.f9670b.zzb());
            case 11:
                return a();
            case 12:
                ListenableFuture listenableFuture = (ListenableFuture) this.f9671c.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new jm0(0, listenableFuture, jyVar, (ScheduledExecutorService) this.f9670b.zzb());
            default:
                return vw0.b((Context) this.f9670b.zzb(), (kw0) this.f9671c.zzb());
        }
    }

    public /* synthetic */ k40(rt1 rt1Var, mt1 mt1Var, int i4) {
        this.f9669a = i4;
        this.f9670b = rt1Var;
        this.f9671c = mt1Var;
    }
}
