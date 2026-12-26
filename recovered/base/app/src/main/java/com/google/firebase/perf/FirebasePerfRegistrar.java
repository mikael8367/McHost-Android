package com.google.firebase.perf;

import a6.o;
import af.y2;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.a0;
import androidx.lifecycle.k0;
import bb.c;
import bb.k;
import bb.u;
import cf.l3;
import com.google.android.gms.internal.ads.r9;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import ic.m;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kc.a;
import kc.b;
import kj.d;
import ra.e;
import uc.f;
import vc.i;
import yc.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* JADX INFO: Access modifiers changed from: private */
    public static a lambda$getComponents$0(u uVar, c cVar) {
        AppStartTrace appStartTrace;
        int i4;
        r9 r9Var;
        e eVar = (e) cVar.a(e.class);
        ra.a aVar = (ra.a) cVar.c(ra.a.class).get();
        Executor executor = (Executor) cVar.d(uVar);
        a aVar2 = new a();
        eVar.a();
        Context context = eVar.f31526a;
        mc.a aVarE = mc.a.e();
        aVarE.getClass();
        mc.a.f28139d.f28601b = i.a(context);
        aVarE.f28143c.c(context);
        lc.c cVarA = lc.c.a();
        synchronized (cVarA) {
            if (!cVarA.L) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Application) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(cVarA);
                    cVarA.L = true;
                }
            }
        }
        kc.c cVar2 = new kc.c();
        synchronized (cVarA.C) {
            cVarA.C.add(cVar2);
        }
        if (aVar != null) {
            if (AppStartTrace.V != null) {
                appStartTrace = AppStartTrace.V;
            } else {
                f fVar = f.O;
                d dVar = new d(19);
                if (AppStartTrace.V == null) {
                    synchronized (AppStartTrace.class) {
                        try {
                            if (AppStartTrace.V == null) {
                                AppStartTrace.V = new AppStartTrace(fVar, dVar, mc.a.e(), new ThreadPoolExecutor(0, 1, 10 + AppStartTrace.U, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                appStartTrace = AppStartTrace.V;
            }
            synchronized (appStartTrace) {
                if (!appStartTrace.f18370a) {
                    k0.E.f1470f.a(appStartTrace);
                    Context applicationContext2 = context.getApplicationContext();
                    if (applicationContext2 instanceof Application) {
                        ((Application) applicationContext2).registerActivityLifecycleCallbacks(appStartTrace);
                        appStartTrace.R = appStartTrace.R || AppStartTrace.c((Application) applicationContext2);
                        int i10 = Build.VERSION.SDK_INT;
                        int i11 = 2;
                        if (((ActivityManager) ((Application) applicationContext2).getSystemService("activity")) == null) {
                            r9Var = new r9(i11, 17);
                        } else {
                            try {
                                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                                i4 = runningAppProcessInfo.importance;
                            } catch (Throwable unused) {
                                i4 = -1;
                            }
                            if (i10 >= 34) {
                                r9Var = new r9(i4 == 100 ? 1 : 2, 17);
                            } else {
                                r9Var = new r9(i11, 17);
                            }
                        }
                        appStartTrace.S = r9Var;
                        appStartTrace.f18370a = true;
                        appStartTrace.f18374e = (Application) applicationContext2;
                    }
                }
            }
            if (Build.VERSION.SDK_INT < 34) {
                executor.execute(new a0(appStartTrace, 18));
            }
        }
        SessionManager.getInstance().initializeGaugeCollection();
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b providesFirebasePerformance(c cVar) {
        cVar.a(a.class);
        y2 y2Var = new y2((e) cVar.a(e.class), (cc.d) cVar.a(cc.d.class), cVar.c(j.class), cVar.c(a7.f.class));
        return (b) ((sf.a) sf.a.a(new kc.d(new nc.b(y2Var, 0), new nc.b(y2Var, 2), new nc.b(y2Var, 1), new nc.b(y2Var, 3), new nc.a(y2Var, 1), new nc.a(y2Var, 0), new nc.a(y2Var, 2)))).get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        u uVar = new u(xa.d.class, Executor.class);
        bb.a aVarB = bb.b.b(b.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(k.c(e.class));
        aVarB.a(new k(1, 1, j.class));
        aVarB.a(k.c(cc.d.class));
        aVarB.a(new k(1, 1, a7.f.class));
        aVarB.a(k.c(a.class));
        aVarB.C = new o(26);
        bb.b bVarB = aVarB.b();
        bb.a aVarB2 = bb.b.b(a.class);
        aVarB2.f2227a = EARLY_LIBRARY_NAME;
        aVarB2.a(k.c(e.class));
        aVarB2.a(k.a(ra.a.class));
        aVarB2.a(new k(uVar, 1, 0));
        aVarB2.c(2);
        aVarB2.C = new m(uVar, 1);
        return Arrays.asList(bVarB, aVarB2.b(), l3.s(LIBRARY_NAME, "22.0.6"));
    }
}
