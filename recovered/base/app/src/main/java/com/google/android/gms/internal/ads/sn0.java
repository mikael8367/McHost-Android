package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sn0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12869a;

    public /* synthetic */ sn0(int i4) {
        this.f12869a = i4;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f12869a) {
            case 0:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new gn0(jyVar, 2);
            case 1:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new gn0(jyVar2, 5);
            case 2:
                return new pq0();
            case 3:
                return new oq0();
            case 4:
                wq0 wq0Var = new wq0();
                try {
                    ec1.a();
                    break;
                } catch (GeneralSecurityException e10) {
                    z7.z.k("Failed to Configure Aead. ".concat(e10.toString()));
                    u7.k.C.f33314h.d("CryptoUtils.registerAead", e10);
                }
                return wq0Var;
            case 5:
                return new yq0();
            case 6:
                return b9.a.f2197a;
            case 7:
                er0 er0Var = new er0();
                er0Var.f7706a = null;
                return er0Var;
            case 8:
                return new pr0();
            case 9:
                jy jyVar3 = ky.f9968f;
                nn1.c(jyVar3);
                return jyVar3;
            case 10:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new tr0());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                if (executorServiceUnconfigurableExecutorService instanceof ra1) {
                    return (ra1) executorServiceUnconfigurableExecutorService;
                }
                return executorServiceUnconfigurableExecutorService instanceof ScheduledExecutorService ? new wa1((ScheduledExecutorService) executorServiceUnconfigurableExecutorService) : new jy(executorServiceUnconfigurableExecutorService);
            case 11:
                wa1 wa1Var = ky.f9967e;
                nn1.c(wa1Var);
                return wa1Var;
            case 12:
                jy jyVar4 = ky.f9968f;
                nn1.c(jyVar4);
                return jyVar4;
            case 13:
                return new jx();
            case 14:
                return new xy0();
            case 15:
                return new sz0();
            case 16:
                return new r01();
            case 17:
                return new d11();
            case 18:
                return new iw0();
            case 19:
                return new y21();
            case 20:
                return new c31();
            default:
                return new v31();
        }
    }
}
