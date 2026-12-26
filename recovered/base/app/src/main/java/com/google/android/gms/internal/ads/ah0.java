package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ah0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6231a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f6232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g70 f6233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f6234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f6235e;

    public ah0(mt1 mt1Var, g70 g70Var, e20 e20Var, mt1 mt1Var2) {
        this.f6232b = mt1Var;
        this.f6233c = g70Var;
        this.f6234d = e20Var;
        this.f6235e = mt1Var2;
    }

    public dm0 a() {
        return new dm0((fn0) this.f6232b.zzb(), this.f6233c.a(), ((e20) this.f6234d).a(), (ey) this.f6235e.zzb(), 1);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0058  */
    /* JADX WARN: Code duplicated, block: B:12:0x0077  */
    /* JADX WARN: Code duplicated, block: B:13:0x0082  */
    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        ListenableFuture listenableFutureI;
        switch (this.f6231a) {
            case 0:
                final qf qfVar = (qf) this.f6232b.zzb();
                final Context contextA = ((e20) this.f6234d).a();
                rq0 rq0VarA = this.f6233c.a();
                long jLongValue = ((Long) this.f6235e.zzb()).longValue();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                ul ulVar = yl.I3;
                v7.r rVar = v7.r.f34166e;
                int iIntValue = ((Integer) rVar.f34169c.a(ulVar)).intValue();
                if (iIntValue != -1) {
                    if (Integer.toString(iIntValue).equals(z7.e0.r(z7.e0.s(rq0VarA.f12490d)))) {
                        u7.k.C.f33316k.getClass();
                        if (System.currentTimeMillis() - jLongValue < ((Integer) rVar.f34169c.a(yl.K3)).intValue()) {
                            final int i4 = 1;
                            listenableFutureI = jyVar.I(new Callable() { // from class: com.google.android.gms.internal.ads.yg0
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    switch (i4) {
                                        case 0:
                                            return qfVar.f12042b.f(contextA);
                                        default:
                                            return qfVar.f12042b.d(contextA);
                                    }
                                }
                            });
                        } else {
                            final int i10 = 0;
                            listenableFutureI = jyVar.I(new Callable() { // from class: com.google.android.gms.internal.ads.yg0
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    switch (i10) {
                                        case 0:
                                            return qfVar.f12042b.f(contextA);
                                        default:
                                            return qfVar.f12042b.d(contextA);
                                    }
                                }
                            });
                        }
                    } else {
                        final int i11 = 0;
                        listenableFutureI = jyVar.I(new Callable() { // from class: com.google.android.gms.internal.ads.yg0
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                switch (i11) {
                                    case 0:
                                        return qfVar.f12042b.f(contextA);
                                    default:
                                        return qfVar.f12042b.d(contextA);
                                }
                            }
                        });
                    }
                } else {
                    u7.k.C.f33316k.getClass();
                    if (System.currentTimeMillis() - jLongValue < ((Integer) rVar.f34169c.a(yl.K3)).intValue()) {
                        final int i12 = 1;
                        listenableFutureI = jyVar.I(new Callable() { // from class: com.google.android.gms.internal.ads.yg0
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                switch (i12) {
                                    case 0:
                                        return qfVar.f12042b.f(contextA);
                                    default:
                                        return qfVar.f12042b.d(contextA);
                                }
                            }
                        });
                    } else {
                        final int i13 = 0;
                        listenableFutureI = jyVar.I(new Callable() { // from class: com.google.android.gms.internal.ads.yg0
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                switch (i13) {
                                    case 0:
                                        return qfVar.f12042b.f(contextA);
                                    default:
                                        return qfVar.f12042b.d(contextA);
                                }
                            }
                        });
                    }
                }
                nn1.c(listenableFutureI);
                return listenableFutureI;
            default:
                return a();
        }
    }

    public ah0(rt1 rt1Var, rt1 rt1Var2, g70 g70Var, rt1 rt1Var3) {
        this.f6232b = rt1Var;
        this.f6234d = rt1Var2;
        this.f6233c = g70Var;
        this.f6235e = rt1Var3;
    }
}
