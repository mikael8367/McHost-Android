package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kx {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public se0 f9949e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f9945a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9946b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9947c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f9948d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f9950f = new AtomicInteger(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f9951g = new AtomicReference(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f9952h = new AtomicReference(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f9953i = new ConcurrentHashMap(9);
    public final Object j = new Object();

    public static final Bundle f(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (Objects.equals(str, "value")) {
                        bundle.putDouble(str, Double.parseDouble((String) map.get(str)));
                    } else {
                        bundle.putString(str, (String) map.get(str));
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
            }
        }
        return bundle;
    }

    public static final boolean g(Context context) {
        ul ulVar = yl.f14962e1;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((Boolean) wlVar.a(ulVar)).booleanValue() || f9.d.a(context, ModuleDescriptor.MODULE_ID) < ((Integer) wlVar2.a(yl.f14980f1)).intValue()) {
            return false;
        }
        if (!((Boolean) wlVar2.a(yl.f14996g1)).booleanValue()) {
            return true;
        }
        try {
            context.getClassLoader().loadClass(Constants.FID_CLASS);
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        }
    }

    public final boolean a(Context context) {
        int iD;
        ul ulVar = yl.W0;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !this.f9948d.get()) {
            if (!((Boolean) rVar.f34169c.a(yl.f15012h1)).booleanValue()) {
                AtomicInteger atomicInteger = this.f9950f;
                if (atomicInteger.get() == -1) {
                    a8.f fVar = v7.p.f34156g.f34157a;
                    v8.f fVar2 = v8.f.f34210b;
                    if (fVar2.d(context, 12451000) != 0 && ((iD = fVar2.d(context, 12451000)) == 0 || iD == 2)) {
                        int i4 = z7.z.f37050b;
                        a8.m.f("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        atomicInteger.set(0);
                    } else {
                        atomicInteger.set(1);
                    }
                }
                if (atomicInteger.get() == 1) {
                }
            }
            return true;
        }
        return false;
    }

    public final String b(Context context) {
        if (!a(context)) {
            return null;
        }
        synchronized (this.f9946b) {
            try {
                String str = this.f9947c;
                if (str != null) {
                    return str;
                }
                String str2 = (String) k(context, "getGmpAppId");
                this.f9947c = str2;
                return str2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String c(Context context) {
        if (a(context)) {
            ul ulVar = yl.f14926c1;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            long jLongValue = ((Long) wlVar.a(ulVar)).longValue();
            if (jLongValue < 0) {
                return (String) k(context, Constants.GET_APP_INSTANCE_ID);
            }
            AtomicReference atomicReference = this.f9945a;
            if (atomicReference.get() == null) {
                ul ulVar2 = yl.f14944d1;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(((Integer) wlVar2.a(ulVar2)).intValue(), ((Integer) wlVar2.a(ulVar2)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new jx(this));
                while (!atomicReference.compareAndSet(null, threadPoolExecutor) && atomicReference.get() == null) {
                }
            }
            try {
                return (String) ((ExecutorService) atomicReference.get()).submit(new a6.u(4, this, context, false)).get(jLongValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public final String d(Context context) {
        Object objK;
        if (a(context) && (objK = k(context, "generateEventId")) != null) {
            return objK.toString();
        }
        return null;
    }

    public final void e(int i4, Context context, String str, String str2, String str3) {
        if (a(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i4);
            h(context, bundle, "_ar", str);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 64 + String.valueOf(i4).length());
            sb2.append("Log a Firebase reward video event, reward type: ");
            sb2.append(str3);
            sb2.append(", reward value: ");
            sb2.append(i4);
            z7.z.k(sb2.toString());
        }
    }

    public final void h(Context context, Bundle bundle, String str, String str2) {
        if (a(context)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e10) {
                String strValueOf = String.valueOf(str2);
                int i4 = z7.z.f37050b;
                a8.m.d("Invalid event ID: ".concat(strValueOf), e10);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            AtomicReference atomicReference = this.f9951g;
            if (m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                ConcurrentHashMap concurrentHashMap = this.f9953i;
                Method declaredMethod = (Method) concurrentHashMap.get("logEventInternal");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        concurrentHashMap.put("logEventInternal", declaredMethod);
                    } catch (Exception unused) {
                        l("logEventInternal", true);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(atomicReference.get(), "am", str, bundle2);
                } catch (Exception unused2) {
                    l("logEventInternal", true);
                }
            }
        }
    }

    public final Method i(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = this.f9953i;
        Method method = (Method) concurrentHashMap.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, null);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            l(str, false);
            return null;
        }
    }

    public final void j(Context context, String str, String str2) {
        AtomicReference atomicReference = this.f9951g;
        if (m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            ConcurrentHashMap concurrentHashMap = this.f9953i;
            Method declaredMethod = (Method) concurrentHashMap.get(str2);
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    concurrentHashMap.put(str2, declaredMethod);
                } catch (Exception unused) {
                    l(str2, false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(atomicReference.get(), str);
                StringBuilder sb2 = new StringBuilder(str2.length() + 37 + String.valueOf(str).length());
                sb2.append("Invoke Firebase method ");
                sb2.append(str2);
                sb2.append(", Ad Unit Id: ");
                sb2.append(str);
                z7.z.k(sb2.toString());
            } catch (Exception unused2) {
                l(str2, false);
            }
        }
    }

    public final Object k(Context context, String str) {
        AtomicReference atomicReference = this.f9951g;
        if (!m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            return null;
        }
        try {
            return i(context, str).invoke(atomicReference.get(), null);
        } catch (Exception unused) {
            l(str, true);
            return null;
        }
    }

    public final void l(String str, boolean z2) {
        AtomicBoolean atomicBoolean = this.f9948d;
        if (atomicBoolean.get()) {
            return;
        }
        String strJ = a4.a.j(new StringBuilder(str.length() + 30), "Invoke Firebase method ", str, " error.");
        int i4 = z7.z.f37050b;
        a8.m.f(strJ);
        if (z2) {
            a8.m.f("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            atomicBoolean.set(true);
        }
        if (this.f9949e != null) {
            if (this.f9952h.get() == null && this.f9951g.get() == null) {
                return;
            }
            bc0 bc0VarA = this.f9949e.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "ga_log_event_error");
            bc0VarA.v("method_name", str);
            bc0VarA.w();
        }
    }

    public final boolean m(Context context, String str, AtomicReference atomicReference, boolean z2) {
        if (atomicReference.get() != null) {
            return true;
        }
        try {
            Object objInvoke = context.getClassLoader().loadClass(str).getDeclaredMethod(Constants.GET_INSTANCE, Context.class).invoke(null, context);
            while (!atomicReference.compareAndSet(null, objInvoke) && atomicReference.get() == null) {
            }
            return true;
        } catch (Exception unused) {
            l(Constants.GET_INSTANCE, z2);
            return false;
        }
    }
}
