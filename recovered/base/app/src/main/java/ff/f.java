package ff;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.room.z0;
import cf.j5;
import cf.n5;
import com.google.android.gms.internal.measurement.g7;
import com.google.android.gms.internal.measurement.h7;
import com.google.android.gms.internal.measurement.k7;
import com.google.android.gms.internal.measurement.v7;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.di.ServiceProvider;
import hb.n;
import hb.p;
import hb.s;
import hb.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;
import wf.z;
import xg.h1;
import xg.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.g f21752a = new a8.g((char) 0, 14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f21753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h1 f21754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s0 f21755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h1 f21756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s0 f21757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile c f21758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f21759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f21760i;
    public static final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final vf.k f21761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f21762l;

    static {
        h1 h1VarC = xg.k.c(new h(false, false));
        f21754c = h1VarC;
        f21755d = new s0(h1VarC);
        h1 h1VarC2 = xg.k.c(Boolean.FALSE);
        f21756e = h1VarC2;
        f21757f = new s0(h1VarC2);
        f21758g = c.f21741a;
        f21759h = new Object();
        j = new ArrayList();
        f21761k = j5.z(new com.unity3d.services.core.di.k(11));
        f21762l = new e(0);
    }

    public static void a(b bVar, d dVar, a aVar) {
        if (!((h) f21755d.f36175a.getValue()).f21768a || f21753b == null) {
            return;
        }
        a8.g gVar = f21752a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (gVar) {
            try {
                Long l10 = (Long) gVar.f296c;
                if (l10 == null || jElapsedRealtime < l10.longValue() || jElapsedRealtime - l10.longValue() >= 60000) {
                    gVar.f296c = Long.valueOf(jElapsedRealtime);
                    gVar.f295b = 0;
                }
                int i4 = gVar.f295b;
                if (i4 >= 120) {
                    return;
                }
                gVar.f295b = i4 + 1;
                Bundle bundle = new Bundle();
                String strName = bVar.name();
                Locale locale = Locale.ROOT;
                bundle.putString("format", x8.b.c(locale, "ROOT", strName, locale, "toLowerCase(...)"));
                String lowerCase = dVar.name().toLowerCase(locale);
                m.e(lowerCase, "toLowerCase(...)");
                bundle.putString("stage", lowerCase);
                String lowerCase2 = aVar.name().toLowerCase(locale);
                m.e(lowerCase2, "toLowerCase(...)");
                bundle.putString("failure", lowerCase2);
                l(bundle, "ad_pipeline");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(h hVar, boolean z2) {
        boolean z8;
        Context context = f21753b;
        if (context == null) {
            m.l("context");
            throw null;
        }
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        m.e(firebaseAnalytics, "getInstance(...)");
        d(firebaseAnalytics, hVar.f21768a);
        synchronized (f21759h) {
            try {
                if (hVar.f21768a) {
                    c region = f21758g;
                    m.f(region, "region");
                    if (z2 && region == c.f21741a) {
                        f21760i = true;
                        vf.k kVar = f21761k;
                        Handler handler = (Handler) kVar.getValue();
                        e eVar = f21762l;
                        handler.removeCallbacks(eVar);
                        ((Handler) kVar.getValue()).postDelayed(eVar, 3000L);
                    } else if (!f21760i) {
                        firebaseAnalytics.a(true);
                        z8 = true;
                    }
                } else {
                    if (f21760i) {
                        f21760i = false;
                        j.clear();
                        ((Handler) f21761k.getValue()).removeCallbacks(f21762l);
                    }
                    firebaseAnalytics.a(false);
                }
                z8 = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!hVar.f21768a) {
            v7 v7Var = firebaseAnalytics.f18323a;
            v7Var.getClass();
            v7Var.c(new k7(v7Var));
        }
        db.b bVarA = db.b.a();
        boolean z10 = hVar.f21769b;
        s sVar = bVarA.f19498a;
        Boolean boolValueOf = Boolean.valueOf(z10);
        v vVar = sVar.f23320b;
        synchronized (vVar) {
            vVar.f23347c = false;
            vVar.f23353i = boolValueOf;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) vVar.f23348d).edit();
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", z10);
            editorEdit.apply();
            synchronized (vVar.f23350f) {
                try {
                    if (vVar.a()) {
                        if (!vVar.f23346b) {
                            ((TaskCompletionSource) vVar.f23351g).trySetResult(null);
                            vVar.f23346b = true;
                        }
                    } else if (vVar.f23346b) {
                        vVar.f23351g = new TaskCompletionSource();
                        vVar.f23346b = false;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (!hVar.f21769b) {
            n nVar = db.b.a().f19498a.f23325g;
            nVar.f23307p.trySetResult(Boolean.FALSE);
            nVar.f23308q.getTask();
        }
        oc.a aVar = kc.b.f25902d;
        kc.b bVar = (kc.b) ra.e.d().b(kc.b.class);
        Boolean boolValueOf2 = Boolean.valueOf(hVar.f21769b);
        synchronized (bVar) {
            try {
                ra.e.d();
                if (bVar.f25904b.f().booleanValue()) {
                    oc.a aVar2 = kc.b.f25902d;
                    if (aVar2.f28601b) {
                        aVar2.f28600a.getClass();
                        Log.i("FirebasePerformance", "Firebase Performance is permanently disabled");
                    }
                } else {
                    mc.a aVar3 = bVar.f25904b;
                    if (!aVar3.f().booleanValue()) {
                        mc.c.r().getClass();
                        aVar3.f28143c.g("isEnabled", Boolean.TRUE.equals(boolValueOf2));
                    }
                    bVar.f25905c = boolValueOf2;
                    if (Boolean.TRUE.equals(boolValueOf2)) {
                        oc.a aVar4 = kc.b.f25902d;
                        if (aVar4.f28601b) {
                            aVar4.f28600a.getClass();
                            Log.i("FirebasePerformance", "Firebase Performance is Enabled");
                        }
                    } else if (Boolean.FALSE.equals(bVar.f25905c)) {
                        oc.a aVar5 = kc.b.f25902d;
                        if (aVar5.f28601b) {
                            aVar5.f28600a.getClass();
                            Log.i("FirebasePerformance", "Firebase Performance is Disabled");
                        }
                    }
                }
            } catch (IllegalStateException unused) {
            }
        }
        h1 h1Var = f21754c;
        h1Var.getClass();
        h1Var.k(null, hVar);
        String strK = k();
        if (z8) {
            v7 v7Var2 = firebaseAnalytics.f18323a;
            v7Var2.getClass();
            v7Var2.c(new g7(v7Var2, (String) null, "ram_class", (Object) strK, false));
        }
        if (hVar.f21769b) {
            try {
                s sVar2 = db.b.a().f19498a;
                sVar2.f23332o.f23721a.a(new z0(13, sVar2, strK));
            } catch (Throwable th4) {
                n5.i(th4);
            }
        }
    }

    public static void d(FirebaseAnalytics firebaseAnalytics, boolean z2) {
        ua.a aVar = ua.a.f33379a;
        ua.a aVar2 = ua.a.f33380b;
        int i4 = i().getInt("usage_consent_text", 0);
        c region = f21758g;
        m.f(region, "region");
        ua.a aVar3 = (z2 && i4 >= 2 && region == c.f21743c) ? aVar : aVar2;
        ua.b bVar = ua.b.f33383b;
        if (!z2) {
            aVar = aVar2;
        }
        vf.g gVar = new vf.g(bVar, aVar);
        ua.b bVar2 = ua.b.f33382a;
        vf.g gVar2 = new vf.g(bVar2, aVar3);
        ua.b bVar3 = ua.b.f33384c;
        vf.g gVar3 = new vf.g(bVar3, aVar3);
        ua.b bVar4 = ua.b.f33385d;
        Map mapP0 = z.p0(gVar, gVar2, gVar3, new vf.g(bVar4, aVar2));
        Bundle bundle = new Bundle();
        ua.a aVar4 = (ua.a) mapP0.get(bVar2);
        if (aVar4 != null) {
            int iOrdinal = aVar4.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        ua.a aVar5 = (ua.a) mapP0.get(bVar);
        if (aVar5 != null) {
            int iOrdinal2 = aVar5.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        ua.a aVar6 = (ua.a) mapP0.get(bVar3);
        if (aVar6 != null) {
            int iOrdinal3 = aVar6.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        ua.a aVar7 = (ua.a) mapP0.get(bVar4);
        if (aVar7 != null) {
            int iOrdinal4 = aVar7.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        v7 v7Var = firebaseAnalytics.f18323a;
        v7Var.getClass();
        v7Var.c(new h7(v7Var, bundle, 1));
    }

    public static void e(boolean z2, boolean z8) {
        boolean z10 = z2 && !((h) f21755d.f36175a.getValue()).f21768a;
        SharedPreferences.Editor editorPutBoolean = i().edit().putBoolean("usage", z2).putBoolean(ServiceProvider.DIAGNOSTICS_EVENT_SENDER, z8);
        if (z10) {
            editorPutBoolean.putInt("usage_consent_text", 2);
        }
        if (!z2) {
            editorPutBoolean.remove("usage_consent_text");
        }
        editorPutBoolean.apply();
        c(new h(z2, z8), z10);
        Boolean bool = Boolean.FALSE;
        h1 h1Var = f21756e;
        h1Var.getClass();
        h1Var.k(null, bool);
    }

    public static void f(String text) {
        m.f(text, "text");
        if (((h) f21755d.f36175a.getValue()).f21769b) {
            try {
                s sVar = db.b.a().f19498a;
                sVar.f23332o.f23721a.b(new p(sVar, System.currentTimeMillis() - sVar.f23322d, text));
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static void g(boolean z2) {
        if (f21753b == null) {
            return;
        }
        synchronized (f21759h) {
            if (!f21760i) {
                return;
            }
            long j10 = z2 ? 3000L : 0L;
            c region = f21758g;
            m.f(region, "region");
            if (region == c.f21741a && j10 < 3000) {
                return;
            }
            f21760i = false;
            ((Handler) f21761k.getValue()).removeCallbacks(f21762l);
            ArrayList arrayList = j;
            List<vf.g> listN0 = wf.m.N0(arrayList);
            arrayList.clear();
            if (!((h) f21755d.f36175a.getValue()).f21768a) {
                return;
            }
            try {
                Context context = f21753b;
                if (context == null) {
                    m.l("context");
                    throw null;
                }
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
                m.e(firebaseAnalytics, "getInstance(...)");
                firebaseAnalytics.a(true);
                String strK = k();
                v7 v7Var = firebaseAnalytics.f18323a;
                v7Var.getClass();
                v7Var.c(new g7(v7Var, (String) null, "ram_class", (Object) strK, false));
                for (vf.g gVar : listN0) {
                    String str = (String) gVar.f34445a;
                    Bundle bundle = (Bundle) gVar.f34446b;
                    v7 v7Var2 = firebaseAnalytics.f18323a;
                    v7Var2.getClass();
                    v7Var2.c(new g7(v7Var2, (String) null, str, bundle, false));
                }
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static void h(String step) {
        m.f(step, "step");
        if (!((h) f21755d.f36175a.getValue()).f21768a || f21753b == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("step", step);
        l(bundle, "retention");
    }

    public static SharedPreferences i() {
        Context context = f21753b;
        if (context != null) {
            return context.getSharedPreferences("optional_telemetry_v1", 0);
        }
        m.l("context");
        throw null;
    }

    public static void j(String str, vf.g... gVarArr) {
        if (!((h) f21755d.f36175a.getValue()).f21768a || f21753b == null) {
            return;
        }
        Bundle bundle = new Bundle();
        for (vf.g gVar : gVarArr) {
            bundle.putString((String) gVar.f34445a, (String) gVar.f34446b);
        }
        l(bundle, str);
    }

    public static String k() {
        Object objI;
        Set set = i.f21770a;
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            Context context = f21753b;
            if (context == null) {
                m.l("context");
                throw null;
            }
            Object systemService = context.getSystemService("activity");
            m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            objI = Long.valueOf(memoryInfo.totalMem);
            if (objI instanceof vf.h) {
                objI = 0L;
            }
            long jLongValue = ((Number) objI).longValue();
            double d10 = jLongValue / 1.0E9d;
            if (jLongValue <= 0) {
                return "unknown";
            }
            if (d10 < 3.5d) {
                return "up_to_3gb";
            }
            if (d10 < 5.5d) {
                return "4_5gb";
            }
            if (d10 < 7.5d) {
                return "6_7gb";
            }
            return d10 < 10.5d ? "8_10gb" : "over_10gb";
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static void l(Bundle bundle, String str) {
        if (!((h) f21755d.f36175a.getValue()).f21768a || f21753b == null) {
            return;
        }
        synchronized (f21759h) {
            if (f21760i) {
                ArrayList arrayList = j;
                if (arrayList.size() < 50) {
                    arrayList.add(new vf.g(str, bundle));
                }
                return;
            }
            try {
                Context context = f21753b;
                if (context == null) {
                    m.l("context");
                    throw null;
                }
                v7 v7Var = FirebaseAnalytics.getInstance(context).f18323a;
                v7Var.getClass();
                v7Var.c(new g7(v7Var, (String) null, str, bundle, false));
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static void m(xe.g config, String str, long j10) {
        String str2;
        m.f(config, "config");
        f("server ".concat(str));
        vf.g gVar = new vf.g("milestone", str);
        vf.g gVar2 = new vf.g("software", p(config));
        if (str.equals("running")) {
            Set set = i.f21770a;
            if (j10 < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
                str2 = "under_30s";
            } else if (j10 < 60000) {
                str2 = "30_60s";
            } else if (j10 < UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
                str2 = "1_2min";
            } else {
                str2 = j10 < 300000 ? "2_5min" : "over_5min";
            }
        } else {
            str2 = "none";
        }
        j("server_milestone", gVar, gVar2, new vf.g("start_time", str2));
    }

    public static void n(xe.g config, String str, String str2, int i4) {
        String strC;
        m.f(config, "config");
        Set set = i.f21770a;
        String strC2 = null;
        if (!ze.m.f37369b.contains(str)) {
            str = null;
        }
        if (str != null) {
            Locale locale = Locale.ROOT;
            strC = x8.b.c(locale, "ROOT", str, locale, "toLowerCase(...)");
        } else {
            strC = null;
        }
        if (strC == null) {
            return;
        }
        if (!wf.l.W(new String[]{"INSTALL", "LOAD_CONTENT", "START_JVM", "RUNNING"}).contains(str2)) {
            str2 = null;
        }
        if (str2 != null) {
            Locale locale2 = Locale.ROOT;
            strC2 = x8.b.c(locale2, "ROOT", str2, locale2, "toLowerCase(...)");
        }
        if (strC2 == null) {
            strC2 = "other";
        }
        f("server problem " + strC + " during " + strC2);
        j("server_problem", new vf.g("category", strC), new vf.g("phase", strC2), new vf.g("software", p(config)), new vf.g("java", (8 > i4 || i4 >= 41) ? "unknown" : String.valueOf(i4)));
    }

    public static void o(String str, IllegalStateException illegalStateException) {
        j("server_start_blocked", new vf.g("where", str));
        if (((h) f21755d.f36175a.getValue()).f21769b) {
            try {
                db.b bVarA = db.b.a();
                IllegalStateException illegalStateException2 = new IllegalStateException("Foreground service start blocked (" + str + ')');
                illegalStateException2.setStackTrace(illegalStateException.getStackTrace());
                s sVar = bVarA.f19498a;
                Map map = Collections.EMPTY_MAP;
                sVar.f23332o.f23721a.a(new z0(sVar, illegalStateException2));
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static String p(xe.g gVar) {
        Set set = i.f21770a;
        String type = xe.d.c(gVar);
        String str = gVar.I;
        String str2 = gVar.H;
        m.f(type, "type");
        String strA = i.a(str);
        if (sg.k.s0(strA)) {
            strA = i.a(str2);
        }
        if (!sg.k.s0(strA)) {
            type = strA;
        }
        Locale ROOT = Locale.ROOT;
        m.e(ROOT, "ROOT");
        String upperCase = type.toUpperCase(ROOT);
        m.e(upperCase, "toUpperCase(...)");
        if (!i.f21770a.contains(upperCase)) {
            upperCase = null;
        }
        if (upperCase == null) {
            upperCase = "unknown";
        }
        String lowerCase = upperCase.toLowerCase(ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
