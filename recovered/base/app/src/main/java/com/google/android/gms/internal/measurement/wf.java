package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.internal.ads.ur;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f17763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f17764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f17765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f17766d;

    static {
        la.i.j(new Object[]{"androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl"}, 5);
        f17763a = new AtomicReference(la.y.F);
        f17764b = new c1(17);
        f17765c = new WeakHashMap();
        f17766d = new com.google.android.gms.common.api.internal.f0(17);
        new ArrayDeque();
        new ArrayDeque();
    }

    public static kg a() {
        jg jgVarC = c();
        kg kgVar = jgVarC.f17371b;
        if (kgVar != null && kgVar != cg.C) {
            return kgVar;
        }
        ur urVar = ag.C;
        UUID uuidB = xf.f17800c.b();
        String strK = rf.k(uuidB);
        la.i iVar = (la.i) f17763a.get();
        if (!iVar.isEmpty()) {
            iVar.forEach(new zf(0));
        }
        return new ag(uuidB, strK, ag.C, jgVarC);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    public static kg b(jg jgVar, kg kgVar) {
        boolean zEquals;
        jgVar.getClass();
        kg kgVar2 = jgVar.f17371b;
        if (kgVar2 != kgVar) {
            if (kgVar2 == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    zEquals = Trace.isEnabled();
                } else {
                    he.f17285a.getClass();
                    f17764b.getClass();
                    String str = "false";
                    try {
                        str = (String) ie.f17337a.invoke(null, "tiktok_systrace", "false");
                    } catch (Exception e10) {
                        Log.e("SystemProperties", "get error", e10);
                    }
                    zEquals = str.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                }
                jgVar.f17370a = zEquals;
            }
            if (jgVar.f17370a) {
                if (kgVar2 != null) {
                    if (kgVar != null) {
                        if (((rf) kgVar2).f17613a == kgVar && !fb.l(kgVar2)) {
                            Trace.endSection();
                        } else if (kgVar2 == ((rf) kgVar).f17613a && !fb.l(kgVar)) {
                            fb.n(kgVar);
                        }
                    }
                    fb.j(kgVar2);
                    if (kgVar != null) {
                        fb.h(kgVar);
                    }
                } else if (kgVar != null) {
                    fb.h(kgVar);
                }
            }
            if (kgVar2 != kgVar) {
                jgVar.f17371b = kgVar;
                return kgVar2;
            }
        }
        return kgVar;
    }

    public static jg c() {
        return (jg) f17766d.get();
    }
}
