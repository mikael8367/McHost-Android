package ba;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.a0;
import b9.c;
import b9.d;
import bb.m;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f2211n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f2212o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f2213p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f2217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f2219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t9.a f2221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b9.a f2222i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f2223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f2224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f2225m;

    public a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f2214a = new Object();
        this.f2216c = 0;
        this.f2219f = new HashSet();
        this.f2220g = true;
        this.f2222i = b9.a.f2197a;
        this.f2223k = new HashMap();
        this.f2224l = new AtomicInteger(0);
        z.f("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f2221h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new m(sb2.toString(), 16);
        }
        this.f2215b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = d.f2208a;
        synchronized (d.class) {
            Boolean bool = d.f2210c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = u2.b.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                d.f2210c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            packageName = c.b(packageName) ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoB = d9.b.a(context).b(0, packageName);
                    if (applicationInfoB == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i4 = applicationInfoB.uid;
                        workSource = new WorkSource();
                        Method method2 = d.f2209b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i4), packageName);
                            } catch (Exception e10) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                            }
                        } else {
                            Method method3 = d.f2208a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i4));
                                } catch (Exception e11) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f2215b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e12) {
                    Log.wtf("WakeLock", e12.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f2212o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f2213p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f2212o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f2212o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f2225m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public final void a(long j) {
        this.f2224l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f2211n), 1L);
        if (j > 0) {
            jMax = Math.min(j, jMax);
        }
        synchronized (this.f2214a) {
            try {
                if (!b()) {
                    this.f2221h = t9.a.f32880a;
                    this.f2215b.acquire();
                    this.f2222i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f2216c++;
                if (this.f2220g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.f2223k.get(null);
                if (bVar == null) {
                    bVar = new b();
                    this.f2223k.put(null, bVar);
                }
                bVar.f2226a++;
                this.f2222i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j10 > this.f2218e) {
                    this.f2218e = j10;
                    ScheduledFuture scheduledFuture = this.f2217d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f2217d = this.f2225m.schedule(new a0(this, 1), jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z2;
        synchronized (this.f2214a) {
            z2 = this.f2216c > 0;
        }
        return z2;
    }

    public final void c() {
        if (this.f2224l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f2214a) {
            try {
                if (this.f2220g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f2223k.containsKey(null)) {
                    b bVar = (b) this.f2223k.get(null);
                    if (bVar != null) {
                        int i4 = bVar.f2226a - 1;
                        bVar.f2226a = i4;
                        if (i4 == 0) {
                            this.f2223k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f2219f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void e() {
        synchronized (this.f2214a) {
            try {
                if (b()) {
                    if (this.f2220g) {
                        int i4 = this.f2216c - 1;
                        this.f2216c = i4;
                        if (i4 > 0) {
                            return;
                        }
                    } else {
                        this.f2216c = 0;
                    }
                    d();
                    Iterator it = this.f2223k.values().iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f2226a = 0;
                    }
                    this.f2223k.clear();
                    ScheduledFuture scheduledFuture = this.f2217d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f2217d = null;
                        this.f2218e = 0L;
                    }
                    if (this.f2215b.isHeld()) {
                        try {
                            try {
                                this.f2215b.release();
                                if (this.f2221h != null) {
                                    this.f2221h = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.j).concat(" failed to release!"), e10);
                                if (this.f2221h != null) {
                                    this.f2221h = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f2221h != null) {
                                this.f2221h = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
