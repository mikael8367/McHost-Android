package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sf0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12820d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f12822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference f12823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ge0 f12824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f12825i;
    public final Executor j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f12826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ye0 f12827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a8.a f12828m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j90 f12830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final rs0 f12831p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12817a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12818b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12819c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final my f12821e = new my();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f12829n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12832q = true;

    public sf0(Executor executor, Context context, WeakReference weakReference, jy jyVar, ge0 ge0Var, ScheduledExecutorService scheduledExecutorService, ye0 ye0Var, a8.a aVar, j90 j90Var, rs0 rs0Var) {
        this.f12824h = ge0Var;
        this.f12822f = context;
        this.f12823g = weakReference;
        this.f12825i = jyVar;
        this.f12826k = scheduledExecutorService;
        this.j = executor;
        this.f12827l = ye0Var;
        this.f12828m = aVar;
        this.f12830o = j90Var;
        this.f12831p = rs0Var;
        u7.k.C.f33316k.getClass();
        this.f12820d = SystemClock.elapsedRealtime();
        d("com.google.android.gms.ads.MobileAds", 0, "", false);
    }

    public final void a() {
        if (!((Boolean) in.f9096a.o()).booleanValue()) {
            int i4 = this.f12828m.f276c;
            ul ulVar = yl.G2;
            v7.r rVar = v7.r.f34166e;
            if (i4 >= ((Integer) rVar.f34169c.a(ulVar)).intValue() && this.f12832q) {
                if (this.f12817a) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f12817a) {
                            return;
                        }
                        this.f12827l.d();
                        this.f12830o.zze();
                        my myVar = this.f12821e;
                        final int i10 = 0;
                        Runnable runnable = new Runnable(this) { // from class: com.google.android.gms.internal.ads.pf0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ sf0 f11644b;

                            {
                                this.f11644b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i10) {
                                    case 0:
                                        sf0 sf0Var = this.f11644b;
                                        ye0 ye0Var = sf0Var.f12827l;
                                        synchronized (ye0Var) {
                                            try {
                                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue() && !ye0Var.f14852d) {
                                                    HashMap mapE = ye0Var.e();
                                                    mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "init_finished");
                                                    ArrayList arrayList = ye0Var.f14850b;
                                                    arrayList.add(mapE);
                                                    int size = arrayList.size();
                                                    int i11 = 0;
                                                    while (i11 < size) {
                                                        Object obj = arrayList.get(i11);
                                                        i11++;
                                                        ye0Var.f14854f.b((Map) obj);
                                                    }
                                                    ye0Var.f14852d = true;
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        sf0Var.f12830o.zzf();
                                        sf0Var.f12818b = true;
                                        return;
                                    default:
                                        sf0 sf0Var2 = this.f11644b;
                                        synchronized (sf0Var2) {
                                            try {
                                                if (sf0Var2.f12819c) {
                                                    return;
                                                }
                                                u7.k.C.f33316k.getClass();
                                                sf0Var2.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - sf0Var2.f12820d), "Timeout.", false);
                                                sf0Var2.f12827l.c("com.google.android.gms.ads.MobileAds", "timeout");
                                                sf0Var2.f12830o.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                                                sf0Var2.f12821e.c(new Exception());
                                                return;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                }
                            }
                        };
                        Executor executor = this.f12825i;
                        myVar.f10714a.a(runnable, executor);
                        this.f12817a = true;
                        ListenableFuture listenableFutureC = c();
                        final int i11 = 1;
                        this.f12826k.schedule(new Runnable(this) { // from class: com.google.android.gms.internal.ads.pf0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ sf0 f11644b;

                            {
                                this.f11644b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i11) {
                                    case 0:
                                        sf0 sf0Var = this.f11644b;
                                        ye0 ye0Var = sf0Var.f12827l;
                                        synchronized (ye0Var) {
                                            try {
                                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue() && !ye0Var.f14852d) {
                                                    HashMap mapE = ye0Var.e();
                                                    mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "init_finished");
                                                    ArrayList arrayList = ye0Var.f14850b;
                                                    arrayList.add(mapE);
                                                    int size = arrayList.size();
                                                    int i12 = 0;
                                                    while (i12 < size) {
                                                        Object obj = arrayList.get(i12);
                                                        i12++;
                                                        ye0Var.f14854f.b((Map) obj);
                                                    }
                                                    ye0Var.f14852d = true;
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        sf0Var.f12830o.zzf();
                                        sf0Var.f12818b = true;
                                        return;
                                    default:
                                        sf0 sf0Var2 = this.f11644b;
                                        synchronized (sf0Var2) {
                                            try {
                                                if (sf0Var2.f12819c) {
                                                    return;
                                                }
                                                u7.k.C.f33316k.getClass();
                                                sf0Var2.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - sf0Var2.f12820d), "Timeout.", false);
                                                sf0Var2.f12827l.c("com.google.android.gms.ads.MobileAds", "timeout");
                                                sf0Var2.f12830o.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                                                sf0Var2.f12821e.c(new Exception());
                                                return;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                }
                            }
                        }, ((Long) rVar.f34169c.a(yl.I2)).longValue(), TimeUnit.SECONDS);
                        listenableFutureC.a(new ka1(0, listenableFutureC, new vf(this)), executor);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (this.f12817a) {
            return;
        }
        d("com.google.android.gms.ads.MobileAds", 0, "", true);
        this.f12821e.b(Boolean.FALSE);
        this.f12817a = true;
        this.f12818b = true;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f12829n;
        for (String str : concurrentHashMap.keySet()) {
            nq nqVar = (nq) concurrentHashMap.get(str);
            arrayList.add(new nq(str, nqVar.f10968c, nqVar.f10969d, nqVar.f10967b));
        }
        return arrayList;
    }

    public final synchronized ListenableFuture c() {
        u7.k kVar = u7.k.C;
        String str = kVar.f33314h.g().n().f6375e;
        if (!TextUtils.isEmpty(str)) {
            return r41.f(str);
        }
        my myVar = new my();
        z7.b0 b0VarG = kVar.f33314h.g();
        b0VarG.f36947c.add(new pa.k0(22, this, myVar));
        return myVar;
    }

    public final void d(String str, int i4, String str2, boolean z2) {
        this.f12829n.put(str, new nq(str, i4, str2, z2));
    }
}
