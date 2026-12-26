package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.WebView;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dv implements ev {
    public static final Object H = new Object();
    public static ev I;
    public static ev J;
    public static ev K;
    public static Boolean L;
    public final Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7407f;

    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    public dv(Context context, a8.a aVar) {
        PackageInfo packageInfoC;
        String country;
        this.f7404c = new Object();
        this.f7405d = new WeakHashMap();
        this.f7406e = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new tr0()));
        this.F = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f7402a = context;
        this.f7407f = aVar;
        String string = null;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15035i9)).booleanValue()) {
            tx0 tx0Var = a8.f.f287b;
            if (context == null || context.getApplicationInfo() == null) {
                packageInfoC = null;
            } else {
                try {
                    packageInfoC = d9.b.a(context).c(0, context.getApplicationInfo().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoC = null;
                }
            }
        } else {
            packageInfoC = null;
        }
        this.C = packageInfoC;
        ul ulVar = yl.V8;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            tx0 tx0Var2 = a8.f.f287b;
            country = Locale.getDefault().getCountry();
        } else {
            country = "unknown";
        }
        this.D = country;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            Context context2 = this.f7402a;
            tx0 tx0Var3 = a8.f.f287b;
            if (context2 != null) {
                try {
                    PackageInfo packageInfoC2 = d9.b.a(context2).c(128, "com.android.vending");
                    if (packageInfoC2 != null) {
                        string = Integer.toString(packageInfoC2.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            string = "unknown";
        }
        this.E = string;
        if (((Integer) v7.r.f34166e.f34169c.a(yl.R8)).intValue() > 0) {
            this.G = new HashSet();
        }
    }

    public static ev a(Context context) {
        synchronized (H) {
            try {
                if (I == null) {
                    if (h(context)) {
                        I = new dv(context, a8.a.e());
                    } else {
                        I = new mr(10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return I;
    }

    public static ev d(Context context, a8.a aVar) {
        synchronized (H) {
            try {
                if (K == null) {
                    boolean z2 = false;
                    if (((Boolean) wm.f14247c.o()).booleanValue()) {
                        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.P8)).booleanValue() || ((Boolean) wm.f14245a.o()).booleanValue()) {
                            z2 = true;
                        }
                    }
                    if (h(context)) {
                        dv dvVar = new dv(context, aVar);
                        dvVar.i();
                        Thread.setDefaultUncaughtExceptionHandler(new bv(dvVar, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        K = dvVar;
                    } else if (!z2 || context == null) {
                        K = new mr(10);
                    } else {
                        dv dvVar2 = new dv(context, aVar);
                        dvVar2.f7403b = true;
                        dvVar2.i();
                        Thread.setDefaultUncaughtExceptionHandler(new bv(dvVar2, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        K = dvVar2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return K;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:11:0x002b, B:14:0x0039, B:15:0x0042), top: B:20:0x0003 }] */
    public static ev e(Context context) {
        synchronized (H) {
            try {
                if (J == null) {
                    ul ulVar = yl.Q8;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        if (((Boolean) rVar.f34169c.a(yl.P8)).booleanValue() || context == null) {
                            J = new mr(10);
                        } else {
                            J = new dv(context, a8.a.e());
                        }
                    } else {
                        J = new mr(10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return J;
    }

    public static String f(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static boolean h(Context context) {
        if (context != null) {
            synchronized (H) {
                try {
                    if (L == null) {
                        L = Boolean.valueOf(v7.p.f34156g.f34161e.nextInt(100) < ((Integer) v7.r.f34166e.f34169c.a(yl.Ce)).intValue());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (L.booleanValue()) {
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.P8)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ev
    public void b(String str, Throwable th2) {
        if (this.f7403b) {
            return;
        }
        c(th2, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.ev
    public void c(Throwable th2, String str, float f10) {
        Throwable th3;
        String strD;
        boolean zD;
        String packageName;
        ActivityManager.MemoryInfo memoryInfoI;
        Context context = this.f7402a;
        if (this.f7403b) {
            return;
        }
        tx0 tx0Var = a8.f.f287b;
        if (((Boolean) mn.f10654e.o()).booleanValue()) {
            th3 = th2;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th3 = null;
            while (!linkedList.isEmpty()) {
                Throwable th4 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th4.getStackTrace();
                boolean z2 = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15112n3)).booleanValue() && stackTrace != null && stackTrace.length == 0 && a8.f.o(th4.getClass().getName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th4.getClass().getName(), "<filtered>", "<filtered>", 1));
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (a8.f.o(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z2 = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z2) {
                    th3 = th3 == null ? new Throwable(th4.getMessage()) : new Throwable(th4.getMessage(), th3);
                    th3.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th3 != null) {
            String name = th2.getClass().getName();
            String strF = f(th2);
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15169qa)).booleanValue() || (strD = a8.f.d(f(th2), "SHA-256")) == null) {
                strD = "";
            }
            double d10 = f10;
            double dRandom = Math.random();
            int i4 = f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (int) (1.0f / f10) : 1;
            if (dRandom < d10) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    zD = d9.b.a(context).d();
                } catch (Throwable th5) {
                    a8.m.d("Error fetching instant app info", th5);
                    zD = false;
                }
                try {
                    packageName = context.getPackageName();
                } catch (Throwable unused) {
                    a8.m.f("Cannot obtain package name, proceeding.");
                    packageName = "unknown";
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zD)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str2 = Build.MANUFACTURER;
                String strJ = Build.MODEL;
                if (!strJ.startsWith(str2)) {
                    strJ = a4.a.j(new StringBuilder(s.f0.h(1, str2) + strJ.length()), str2, " ", strJ);
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", strJ);
                a8.a aVar = (a8.a) this.f7407f;
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("js", aVar.f274a).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strF);
                v7.r rVar = v7.r.f34166e;
                zq0 zq0Var = rVar.f34167a;
                wl wlVar = rVar.f34169c;
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("eids", TextUtils.join(",", zq0Var.w())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "982601081").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i4)).appendQueryParameter("pb_tm", String.valueOf(mn.f10652c.o()));
                v8.f.f34210b.getClass();
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("gmscv", String.valueOf(v8.f.a(context)));
                boolean z8 = aVar.f278e;
                String str3 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("lite", true != z8 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                if (!TextUtils.isEmpty(strD)) {
                    builderAppendQueryParameter6.appendQueryParameter("hash", strD);
                }
                if (((Boolean) wlVar.a(yl.W8)).booleanValue() && (memoryInfoI = a8.f.i(context)) != null) {
                    builderAppendQueryParameter6.appendQueryParameter("available_memory", Long.toString(memoryInfoI.availMem));
                    builderAppendQueryParameter6.appendQueryParameter("total_memory", Long.toString(memoryInfoI.totalMem));
                    if (true != memoryInfoI.lowMemory) {
                        str3 = "0";
                    }
                    builderAppendQueryParameter6.appendQueryParameter("is_low_memory", str3);
                }
                if (((Boolean) wlVar.a(yl.V8)).booleanValue()) {
                    String str4 = (String) this.D;
                    if (!TextUtils.isEmpty(str4)) {
                        builderAppendQueryParameter6.appendQueryParameter("countrycode", str4);
                    }
                    String str5 = (String) this.E;
                    if (!TextUtils.isEmpty(str5)) {
                        builderAppendQueryParameter6.appendQueryParameter("psv", str5);
                    }
                    PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                    if (currentWebViewPackage != null) {
                        builderAppendQueryParameter6.appendQueryParameter("wvvc", Integer.toString(currentWebViewPackage.versionCode));
                        builderAppendQueryParameter6.appendQueryParameter("wvvn", currentWebViewPackage.versionName);
                        builderAppendQueryParameter6.appendQueryParameter("wvpn", currentWebViewPackage.packageName);
                    }
                }
                PackageInfo packageInfo = (PackageInfo) this.C;
                if (packageInfo != null) {
                    builderAppendQueryParameter6.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    builderAppendQueryParameter6.appendQueryParameter("appvn", packageInfo.versionName);
                }
                if (((Boolean) wlVar.a(yl.f15138od)).booleanValue()) {
                    String strJ2 = a8.f.j(context);
                    builderAppendQueryParameter6.appendQueryParameter("uev", strJ2 != null ? strJ2 : "");
                }
                arrayList2.add(builderAppendQueryParameter6.toString());
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    ((ExecutorService) this.f7406e).execute(new pa.k0(9, new a8.p(context, null), (String) obj));
                }
            }
        }
    }

    public void g(Throwable th2) {
        Context context;
        SharedPreferences sharedPreferences;
        HashSet hashSet = (HashSet) this.G;
        if (th2 != null) {
            boolean zO = false;
            boolean zEquals = false;
            for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zO |= a8.f.o(stackTraceElement.getClassName());
                    zEquals |= dv.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            int iIntValue = ((Integer) v7.r.f34166e.f34169c.a(yl.R8)).intValue();
            if (iIntValue > 0) {
                if (hashSet.size() >= iIntValue) {
                    return;
                }
                String strD = a8.f.d(f(th2), "SHA-256");
                if (strD == null) {
                    strD = "";
                }
                if (hashSet.contains(strD)) {
                    return;
                } else {
                    hashSet.add(strD);
                }
            }
            if (!zO || zEquals) {
                return;
            }
            if (!this.f7403b) {
                b("", th2);
            }
            if (((AtomicBoolean) this.F).getAndSet(true) || !((Boolean) wm.f14247c.o()).booleanValue() || (sharedPreferences = (context = this.f7402a).getSharedPreferences("admob", 0)) == null) {
                return;
            }
            sharedPreferences.edit().putInt("crash_without_write", iz.J(context, "crash_without_write") + 1).commit();
        }
    }

    public void i() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.f7404c) {
            ((WeakHashMap) this.f7405d).put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new bv(this, thread.getUncaughtExceptionHandler(), 1));
    }

    public List j() {
        com.google.android.gms.common.api.internal.z zVar;
        Spatializer spatializer;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 32 || (zVar = (com.google.android.gms.common.api.internal.z) this.D) == null) {
            s61 s61Var = v61.f13811b;
            return r71.f12346e;
        }
        Spatializer spatializer2 = (Spatializer) zVar.f6057b;
        if (spatializer2 == null || !zVar.f6056a || !spatializer2.isAvailable() || (spatializer = (Spatializer) zVar.f6057b) == null || !spatializer.isEnabled()) {
            s61 s61Var2 = v61.f13811b;
            return r71.f12346e;
        }
        if (i4 < 36) {
            return v61.j(252);
        }
        Spatializer spatializer3 = (Spatializer) zVar.f6057b;
        spatializer3.getClass();
        return m0.c(spatializer3).getSpatializedChannelMasks();
    }

    public void k(sw1 sw1Var) {
        if (!this.f7403b || sw1Var.equals((sw1) this.E)) {
            return;
        }
        this.E = sw1Var;
        rx1 rx1Var = (rx1) ((tk0) this.f7404c).f13270b;
        rx1Var.e();
        sw1 sw1Var2 = rx1Var.f12558e;
        if (sw1Var2 == null || sw1Var.equals(sw1Var2)) {
            return;
        }
        rx1Var.f12558e = sw1Var;
        zg0 zg0Var = rx1Var.f12556c;
        if (zg0Var != null) {
            zg0Var.c(-1, qx1.f12187b);
            zg0Var.d();
        }
    }

    public void l() {
        List listJ = j();
        a60 a60Var = (a60) this.G;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.F;
        r71 r71Var = sw1.f12954e;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.f7402a;
        k(sw1.a(context, context.registerReceiver(null, intentFilter), a60Var, audioDeviceInfo, listJ));
    }

    public dv(Context context, tk0 tk0Var, a60 a60Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f7402a = applicationContext;
        this.f7404c = tk0Var;
        this.G = a60Var;
        this.F = audioDeviceInfo;
        String str = zr0.f15760a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.f7405d = handler;
        this.f7406e = new tw1(this);
        this.f7407f = new lg(this, 5);
        r71 r71Var = sw1.f12954e;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.C = uriFor != null ? new uw1(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }
}
