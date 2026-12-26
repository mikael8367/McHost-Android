package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.google.android.gms.internal.ads.r9;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kj.d;
import pc.b;
import pc.c;
import ra.e;
import sc.a;
import uc.f;
import vc.h;
import wc.l;
import wc.o0;
import wc.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, u {
    public static final h T = new h();
    public static final long U = TimeUnit.MINUTES.toMicros(1);
    public static volatile AppStartTrace V;
    public static ThreadPoolExecutor W;
    public final h C;
    public final h D;
    public a N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f18371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mc.a f18372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f18373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Application f18374e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18370a = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18375f = false;
    public h E = null;
    public h F = null;
    public h G = null;
    public h H = null;
    public h I = null;
    public h J = null;
    public h K = null;
    public h L = null;
    public h M = null;
    public boolean O = false;
    public int P = 0;
    public final c Q = new c(this);
    public boolean R = false;
    public r9 S = null;

    public AppStartTrace(f fVar, d dVar, mc.a aVar, ThreadPoolExecutor threadPoolExecutor) {
        h hVar = null;
        this.f18371b = fVar;
        this.f18372c = aVar;
        W = threadPoolExecutor;
        o0 o0VarZ = r0.z();
        o0VarZ.s("_experiment_app_start_ttid");
        this.f18373d = o0VarZ;
        long startElapsedRealtime = Process.getStartElapsedRealtime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(startElapsedRealtime);
        this.C = new h((micros - h.a()) + h.e(), micros);
        ra.a aVar2 = (ra.a) e.d().b(ra.a.class);
        if (aVar2 != null) {
            long micros2 = timeUnit.toMicros(aVar2.f31518b);
            hVar = new h((micros2 - h.a()) + h.e(), micros2);
        }
        this.D = hVar;
    }

    public static boolean c(Application application) {
        ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = application.getPackageName();
        String strY = l.c.y(packageName, ":");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(strY))) {
                return true;
            }
        }
        return false;
    }

    public final h a() {
        h hVar = this.D;
        return hVar != null ? hVar : T;
    }

    public final h b() {
        h hVar = this.C;
        return hVar != null ? hVar : a();
    }

    public final void d(o0 o0Var) {
        if (this.K == null || this.L == null || this.M == null) {
            return;
        }
        W.execute(new b(0, this, o0Var));
        e();
    }

    public final synchronized void e() {
        if (this.f18370a) {
            k0.E.f1470f.c(this);
            this.f18374e.unregisterActivityLifecycleCallbacks(this);
            this.f18370a = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                r9 r9Var = this.S;
                if (r9Var == null || r9Var.f12355b != 1) {
                    this.O = true;
                }
            } else if (this.F != null) {
                this.O = true;
                this.F = null;
            }
            if (!this.O && this.E == null) {
                this.R = this.R || c(this.f18374e);
                new WeakReference(activity);
                this.E = new h();
                if (b().c(this.E) > U) {
                    this.f18375f = true;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.O || this.f18375f) {
            return;
        }
        mc.a aVar = this.f18372c;
        aVar.getClass();
        vc.d dVarH = aVar.h(mc.d.r());
        if ((dVarH.b() ? ((Boolean) dVarH.a()).booleanValue() : false) && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.Q);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [pc.a] */
    /* JADX WARN: Type inference failed for: r3v4, types: [pc.a] */
    /* JADX WARN: Type inference failed for: r4v5, types: [pc.a] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        try {
            if (!this.O && !this.f18375f) {
                mc.a aVar = this.f18372c;
                aVar.getClass();
                vc.d dVarH = aVar.h(mc.d.r());
                boolean zBooleanValue = dVarH.b() ? ((Boolean) dVarH.a()).booleanValue() : false;
                if (zBooleanValue && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.Q);
                    final int i4 = 0;
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(new vc.b(viewFindViewById, new Runnable(this) { // from class: pc.a

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ AppStartTrace f29912b;

                        {
                            this.f29912b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10 = i4;
                            AppStartTrace appStartTrace = this.f29912b;
                            switch (i10) {
                                case 0:
                                    o0 o0Var = appStartTrace.f18373d;
                                    if (appStartTrace.M == null) {
                                        appStartTrace.M = new h();
                                        o0 o0VarZ = r0.z();
                                        o0VarZ.s("_experiment_onDrawFoQ");
                                        o0VarZ.q(appStartTrace.b().f34281a);
                                        o0VarZ.r(appStartTrace.b().c(appStartTrace.M));
                                        o0Var.l((r0) o0VarZ.build());
                                        if (appStartTrace.C != null) {
                                            o0 o0VarZ2 = r0.z();
                                            o0VarZ2.s("_experiment_procStart_to_classLoad");
                                            o0VarZ2.q(appStartTrace.b().f34281a);
                                            o0VarZ2.r(appStartTrace.b().c(appStartTrace.a()));
                                            o0Var.l((r0) o0VarZ2.build());
                                        }
                                        o0Var.p(appStartTrace.R ? AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE : "false");
                                        o0Var.o(appStartTrace.P, "onDrawCount");
                                        o0Var.j(appStartTrace.N.a());
                                        appStartTrace.d(o0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    o0 o0Var2 = appStartTrace.f18373d;
                                    if (appStartTrace.K == null) {
                                        appStartTrace.K = new h();
                                        o0Var2.q(appStartTrace.b().f34281a);
                                        o0Var2.r(appStartTrace.b().c(appStartTrace.K));
                                        appStartTrace.d(o0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    o0 o0Var3 = appStartTrace.f18373d;
                                    if (appStartTrace.L == null) {
                                        appStartTrace.L = new h();
                                        o0 o0VarZ3 = r0.z();
                                        o0VarZ3.s("_experiment_preDrawFoQ");
                                        o0VarZ3.q(appStartTrace.b().f34281a);
                                        o0VarZ3.r(appStartTrace.b().c(appStartTrace.L));
                                        o0Var3.l((r0) o0VarZ3.build());
                                        appStartTrace.d(o0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    h hVar = AppStartTrace.T;
                                    o0 o0VarZ4 = r0.z();
                                    o0VarZ4.s("_as");
                                    o0VarZ4.q(appStartTrace.a().f34281a);
                                    o0VarZ4.r(appStartTrace.a().c(appStartTrace.H));
                                    ArrayList arrayList = new ArrayList(3);
                                    o0 o0VarZ5 = r0.z();
                                    o0VarZ5.s("_astui");
                                    o0VarZ5.q(appStartTrace.a().f34281a);
                                    o0VarZ5.r(appStartTrace.a().c(appStartTrace.E));
                                    arrayList.add((r0) o0VarZ5.build());
                                    if (appStartTrace.G != null) {
                                        o0 o0VarZ6 = r0.z();
                                        o0VarZ6.s("_astfd");
                                        o0VarZ6.q(appStartTrace.E.f34281a);
                                        o0VarZ6.r(appStartTrace.E.c(appStartTrace.G));
                                        arrayList.add((r0) o0VarZ6.build());
                                        o0 o0VarZ7 = r0.z();
                                        o0VarZ7.s("_asti");
                                        o0VarZ7.q(appStartTrace.G.f34281a);
                                        o0VarZ7.r(appStartTrace.G.c(appStartTrace.H));
                                        arrayList.add((r0) o0VarZ7.build());
                                    }
                                    o0VarZ4.i(arrayList);
                                    o0VarZ4.j(appStartTrace.N.a());
                                    appStartTrace.f18371b.c((r0) o0VarZ4.build(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }));
                    final int i10 = 1;
                    final int i11 = 2;
                    viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new vc.e(viewFindViewById, new Runnable(this) { // from class: pc.a

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ AppStartTrace f29912b;

                        {
                            this.f29912b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i12 = i10;
                            AppStartTrace appStartTrace = this.f29912b;
                            switch (i12) {
                                case 0:
                                    o0 o0Var = appStartTrace.f18373d;
                                    if (appStartTrace.M == null) {
                                        appStartTrace.M = new h();
                                        o0 o0VarZ = r0.z();
                                        o0VarZ.s("_experiment_onDrawFoQ");
                                        o0VarZ.q(appStartTrace.b().f34281a);
                                        o0VarZ.r(appStartTrace.b().c(appStartTrace.M));
                                        o0Var.l((r0) o0VarZ.build());
                                        if (appStartTrace.C != null) {
                                            o0 o0VarZ2 = r0.z();
                                            o0VarZ2.s("_experiment_procStart_to_classLoad");
                                            o0VarZ2.q(appStartTrace.b().f34281a);
                                            o0VarZ2.r(appStartTrace.b().c(appStartTrace.a()));
                                            o0Var.l((r0) o0VarZ2.build());
                                        }
                                        o0Var.p(appStartTrace.R ? AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE : "false");
                                        o0Var.o(appStartTrace.P, "onDrawCount");
                                        o0Var.j(appStartTrace.N.a());
                                        appStartTrace.d(o0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    o0 o0Var2 = appStartTrace.f18373d;
                                    if (appStartTrace.K == null) {
                                        appStartTrace.K = new h();
                                        o0Var2.q(appStartTrace.b().f34281a);
                                        o0Var2.r(appStartTrace.b().c(appStartTrace.K));
                                        appStartTrace.d(o0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    o0 o0Var3 = appStartTrace.f18373d;
                                    if (appStartTrace.L == null) {
                                        appStartTrace.L = new h();
                                        o0 o0VarZ3 = r0.z();
                                        o0VarZ3.s("_experiment_preDrawFoQ");
                                        o0VarZ3.q(appStartTrace.b().f34281a);
                                        o0VarZ3.r(appStartTrace.b().c(appStartTrace.L));
                                        o0Var3.l((r0) o0VarZ3.build());
                                        appStartTrace.d(o0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    h hVar = AppStartTrace.T;
                                    o0 o0VarZ4 = r0.z();
                                    o0VarZ4.s("_as");
                                    o0VarZ4.q(appStartTrace.a().f34281a);
                                    o0VarZ4.r(appStartTrace.a().c(appStartTrace.H));
                                    ArrayList arrayList = new ArrayList(3);
                                    o0 o0VarZ5 = r0.z();
                                    o0VarZ5.s("_astui");
                                    o0VarZ5.q(appStartTrace.a().f34281a);
                                    o0VarZ5.r(appStartTrace.a().c(appStartTrace.E));
                                    arrayList.add((r0) o0VarZ5.build());
                                    if (appStartTrace.G != null) {
                                        o0 o0VarZ6 = r0.z();
                                        o0VarZ6.s("_astfd");
                                        o0VarZ6.q(appStartTrace.E.f34281a);
                                        o0VarZ6.r(appStartTrace.E.c(appStartTrace.G));
                                        arrayList.add((r0) o0VarZ6.build());
                                        o0 o0VarZ7 = r0.z();
                                        o0VarZ7.s("_asti");
                                        o0VarZ7.q(appStartTrace.G.f34281a);
                                        o0VarZ7.r(appStartTrace.G.c(appStartTrace.H));
                                        arrayList.add((r0) o0VarZ7.build());
                                    }
                                    o0VarZ4.i(arrayList);
                                    o0VarZ4.j(appStartTrace.N.a());
                                    appStartTrace.f18371b.c((r0) o0VarZ4.build(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }, new Runnable(this) { // from class: pc.a

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ AppStartTrace f29912b;

                        {
                            this.f29912b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i12 = i11;
                            AppStartTrace appStartTrace = this.f29912b;
                            switch (i12) {
                                case 0:
                                    o0 o0Var = appStartTrace.f18373d;
                                    if (appStartTrace.M == null) {
                                        appStartTrace.M = new h();
                                        o0 o0VarZ = r0.z();
                                        o0VarZ.s("_experiment_onDrawFoQ");
                                        o0VarZ.q(appStartTrace.b().f34281a);
                                        o0VarZ.r(appStartTrace.b().c(appStartTrace.M));
                                        o0Var.l((r0) o0VarZ.build());
                                        if (appStartTrace.C != null) {
                                            o0 o0VarZ2 = r0.z();
                                            o0VarZ2.s("_experiment_procStart_to_classLoad");
                                            o0VarZ2.q(appStartTrace.b().f34281a);
                                            o0VarZ2.r(appStartTrace.b().c(appStartTrace.a()));
                                            o0Var.l((r0) o0VarZ2.build());
                                        }
                                        o0Var.p(appStartTrace.R ? AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE : "false");
                                        o0Var.o(appStartTrace.P, "onDrawCount");
                                        o0Var.j(appStartTrace.N.a());
                                        appStartTrace.d(o0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    o0 o0Var2 = appStartTrace.f18373d;
                                    if (appStartTrace.K == null) {
                                        appStartTrace.K = new h();
                                        o0Var2.q(appStartTrace.b().f34281a);
                                        o0Var2.r(appStartTrace.b().c(appStartTrace.K));
                                        appStartTrace.d(o0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    o0 o0Var3 = appStartTrace.f18373d;
                                    if (appStartTrace.L == null) {
                                        appStartTrace.L = new h();
                                        o0 o0VarZ3 = r0.z();
                                        o0VarZ3.s("_experiment_preDrawFoQ");
                                        o0VarZ3.q(appStartTrace.b().f34281a);
                                        o0VarZ3.r(appStartTrace.b().c(appStartTrace.L));
                                        o0Var3.l((r0) o0VarZ3.build());
                                        appStartTrace.d(o0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    h hVar = AppStartTrace.T;
                                    o0 o0VarZ4 = r0.z();
                                    o0VarZ4.s("_as");
                                    o0VarZ4.q(appStartTrace.a().f34281a);
                                    o0VarZ4.r(appStartTrace.a().c(appStartTrace.H));
                                    ArrayList arrayList = new ArrayList(3);
                                    o0 o0VarZ5 = r0.z();
                                    o0VarZ5.s("_astui");
                                    o0VarZ5.q(appStartTrace.a().f34281a);
                                    o0VarZ5.r(appStartTrace.a().c(appStartTrace.E));
                                    arrayList.add((r0) o0VarZ5.build());
                                    if (appStartTrace.G != null) {
                                        o0 o0VarZ6 = r0.z();
                                        o0VarZ6.s("_astfd");
                                        o0VarZ6.q(appStartTrace.E.f34281a);
                                        o0VarZ6.r(appStartTrace.E.c(appStartTrace.G));
                                        arrayList.add((r0) o0VarZ6.build());
                                        o0 o0VarZ7 = r0.z();
                                        o0VarZ7.s("_asti");
                                        o0VarZ7.q(appStartTrace.G.f34281a);
                                        o0VarZ7.r(appStartTrace.G.c(appStartTrace.H));
                                        arrayList.add((r0) o0VarZ7.build());
                                    }
                                    o0VarZ4.i(arrayList);
                                    o0VarZ4.j(appStartTrace.N.a());
                                    appStartTrace.f18371b.c((r0) o0VarZ4.build(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }));
                }
                if (this.H != null) {
                    return;
                }
                new WeakReference(activity);
                this.H = new h();
                this.N = SessionManager.getInstance().perfSession();
                oc.a.d().a("onResume(): " + activity.getClass().getName() + ": " + a().c(this.H) + " microseconds");
                final int i12 = 3;
                W.execute(new Runnable(this) { // from class: pc.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ AppStartTrace f29912b;

                    {
                        this.f29912b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i13 = i12;
                        AppStartTrace appStartTrace = this.f29912b;
                        switch (i13) {
                            case 0:
                                o0 o0Var = appStartTrace.f18373d;
                                if (appStartTrace.M == null) {
                                    appStartTrace.M = new h();
                                    o0 o0VarZ = r0.z();
                                    o0VarZ.s("_experiment_onDrawFoQ");
                                    o0VarZ.q(appStartTrace.b().f34281a);
                                    o0VarZ.r(appStartTrace.b().c(appStartTrace.M));
                                    o0Var.l((r0) o0VarZ.build());
                                    if (appStartTrace.C != null) {
                                        o0 o0VarZ2 = r0.z();
                                        o0VarZ2.s("_experiment_procStart_to_classLoad");
                                        o0VarZ2.q(appStartTrace.b().f34281a);
                                        o0VarZ2.r(appStartTrace.b().c(appStartTrace.a()));
                                        o0Var.l((r0) o0VarZ2.build());
                                    }
                                    o0Var.p(appStartTrace.R ? AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE : "false");
                                    o0Var.o(appStartTrace.P, "onDrawCount");
                                    o0Var.j(appStartTrace.N.a());
                                    appStartTrace.d(o0Var);
                                    break;
                                }
                                break;
                            case 1:
                                o0 o0Var2 = appStartTrace.f18373d;
                                if (appStartTrace.K == null) {
                                    appStartTrace.K = new h();
                                    o0Var2.q(appStartTrace.b().f34281a);
                                    o0Var2.r(appStartTrace.b().c(appStartTrace.K));
                                    appStartTrace.d(o0Var2);
                                    break;
                                }
                                break;
                            case 2:
                                o0 o0Var3 = appStartTrace.f18373d;
                                if (appStartTrace.L == null) {
                                    appStartTrace.L = new h();
                                    o0 o0VarZ3 = r0.z();
                                    o0VarZ3.s("_experiment_preDrawFoQ");
                                    o0VarZ3.q(appStartTrace.b().f34281a);
                                    o0VarZ3.r(appStartTrace.b().c(appStartTrace.L));
                                    o0Var3.l((r0) o0VarZ3.build());
                                    appStartTrace.d(o0Var3);
                                    break;
                                }
                                break;
                            default:
                                h hVar = AppStartTrace.T;
                                o0 o0VarZ4 = r0.z();
                                o0VarZ4.s("_as");
                                o0VarZ4.q(appStartTrace.a().f34281a);
                                o0VarZ4.r(appStartTrace.a().c(appStartTrace.H));
                                ArrayList arrayList = new ArrayList(3);
                                o0 o0VarZ5 = r0.z();
                                o0VarZ5.s("_astui");
                                o0VarZ5.q(appStartTrace.a().f34281a);
                                o0VarZ5.r(appStartTrace.a().c(appStartTrace.E));
                                arrayList.add((r0) o0VarZ5.build());
                                if (appStartTrace.G != null) {
                                    o0 o0VarZ6 = r0.z();
                                    o0VarZ6.s("_astfd");
                                    o0VarZ6.q(appStartTrace.E.f34281a);
                                    o0VarZ6.r(appStartTrace.E.c(appStartTrace.G));
                                    arrayList.add((r0) o0VarZ6.build());
                                    o0 o0VarZ7 = r0.z();
                                    o0VarZ7.s("_asti");
                                    o0VarZ7.q(appStartTrace.G.f34281a);
                                    o0VarZ7.r(appStartTrace.G.c(appStartTrace.H));
                                    arrayList.add((r0) o0VarZ7.build());
                                }
                                o0VarZ4.i(arrayList);
                                o0VarZ4.j(appStartTrace.N.a());
                                appStartTrace.f18371b.c((r0) o0VarZ4.build(), l.FOREGROUND_BACKGROUND);
                                break;
                        }
                    }
                });
                if (!zBooleanValue) {
                    e();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (!this.O && this.G == null && !this.f18375f) {
            this.G = new h();
        }
    }

    @g0(n.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.O || this.f18375f || this.J != null) {
            return;
        }
        this.J = new h();
        o0 o0VarZ = r0.z();
        o0VarZ.s("_experiment_firstBackgrounding");
        o0VarZ.q(b().f34281a);
        o0VarZ.r(b().c(this.J));
        this.f18373d.l((r0) o0VarZ.build());
    }

    @g0(n.ON_START)
    public void onAppEnteredForeground() {
        if (this.O || this.f18375f || this.I != null) {
            return;
        }
        this.I = new h();
        o0 o0VarZ = r0.z();
        o0VarZ.s("_experiment_firstForegrounding");
        o0VarZ.q(b().f34281a);
        o0VarZ.r(b().c(this.I));
        this.f18373d.l((r0) o0VarZ.build());
    }

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
