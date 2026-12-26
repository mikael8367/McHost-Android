package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.unity3d.services.core.fid.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile v7 f17712h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f17713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppMeasurementSdk f17714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile t6 f17718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f17719g;

    public v7(Context context, Bundle bundle) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new q7(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f17713a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f17714b = new AppMeasurementSdk(this);
        this.f17715c = new ArrayList();
        try {
            if (x9.w1.b(context, x9.w1.a(context)) != null) {
                try {
                    Class.forName(Constants.FID_CLASS, false, v7.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f17717e = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        c(new l7(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new u7(this));
        }
    }

    public static v7 e(Context context, Bundle bundle) {
        w8.z.h(context);
        if (f17712h == null) {
            synchronized (v7.class) {
                try {
                    if (f17712h == null) {
                        f17712h = new v7(context, bundle == null ? new Bundle() : new Bundle(bundle));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17712h;
    }

    public final Map a(String str, String str2, boolean z2) {
        q6 q6Var = new q6();
        c(new g7(this, str, str2, z2, q6Var));
        Bundle bundleM = q6Var.M(5000L);
        if (bundleM == null || bundleM.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM.size());
        for (String str3 : bundleM.keySet()) {
            Object obj = bundleM.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final int b(String str) {
        q6 q6Var = new q6();
        c(new l7(this, str, q6Var));
        Integer num = (Integer) q6.Z(q6Var.M(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void c(r7 r7Var) {
        this.f17713a.execute(r7Var);
    }

    public final void d(Exception exc, boolean z2, boolean z8) {
        this.f17717e |= z2;
        if (z2) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z8) {
            c(new j7(this, exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    public final List f(String str, String str2) {
        q6 q6Var = new q6();
        c(new i7(this, str, str2, q6Var));
        List list = (List) q6.Z(q6Var.M(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final long g() {
        q6 q6Var = new q6();
        c(new o7(this, q6Var, 2));
        Long l10 = (Long) q6.Z(q6Var.M(500L), Long.class);
        if (l10 != null) {
            return l10.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i4 = this.f17716d + 1;
        this.f17716d = i4;
        return jNextLong + ((long) i4);
    }
}
