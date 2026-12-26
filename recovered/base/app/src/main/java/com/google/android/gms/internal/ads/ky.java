package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ky {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jy f9963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jy f9964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jy f9965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final iy f9966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wa1 f9967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jy f9968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f9969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jy f9970h;

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    static {
        ThreadPoolExecutor threadPoolExecutor;
        ul ulVar = yl.f14938cd;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (wlVar.b(ulVar) == null || !((Boolean) wlVar2.b(ulVar)).booleanValue()) {
            threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new a8.b("Default", 1));
        } else {
            ul ulVar2 = yl.f14956dd;
            if (wlVar2.b(ulVar2) != null) {
                ul ulVar3 = yl.f14974ed;
                if (wlVar2.b(ulVar3) != null) {
                    threadPoolExecutor = new ThreadPoolExecutor(((Integer) wlVar2.b(ulVar2)).intValue(), ((Integer) wlVar2.b(ulVar2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a8.b("Default", 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(((Boolean) wlVar2.b(ulVar3)).booleanValue());
                } else {
                    threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new a8.b("Default", 1));
                }
            } else {
                threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new a8.b("Default", 1));
            }
        }
        f9963a = new jy((Executor) threadPoolExecutor);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10L, timeUnit, new LinkedBlockingQueue(), new a8.b("Loader", 1));
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        f9964b = new jy((Executor) threadPoolExecutor2);
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new a8.b("Activeview", 1));
        threadPoolExecutor3.allowCoreThreadTimeOut(true);
        f9965c = new jy((Executor) threadPoolExecutor3);
        iy iyVar = new iy(3, new a8.b("Schedule", 1));
        f9966d = iyVar;
        f9967e = new wa1(iyVar);
        f9968f = new jy(new j0());
        f9969g = Executors.newSingleThreadExecutor(new a8.b("AdQualityMetrics", 1));
        f9970h = new jy(da1.f7227a);
    }
}
