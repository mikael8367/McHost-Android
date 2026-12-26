package ze;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import cf.n5;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f37386a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h1 f37387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xg.s0 f37388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f37389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static k0 f37390e;

    static {
        h1 h1VarC = xg.k.c(null);
        f37387b = h1VarC;
        f37388c = new xg.s0(h1VarC);
    }

    public static int b(Context context) {
        Object objI;
        try {
            objI = Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count", -1));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = -1;
        }
        return ((Number) objI).intValue();
    }

    public static l0 f(Context context, String str, kg.c cVar) {
        Object objI;
        l0 l0VarP;
        try {
            objI = context.getApplicationContext().getSharedPreferences("server_run_marker_v1", 0);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) objI;
        if (sharedPreferences != null && (l0VarP = c.p(sharedPreferences.getString("active", null))) != null) {
            if (!kotlin.jvm.internal.m.a(l0VarP.f37357b, str)) {
                l0VarP = null;
            }
            if (l0VarP != null) {
                l0 l0Var = (l0) cVar.invoke(l0VarP);
                try {
                    sharedPreferences.edit().putString("active", l0Var.b()).commit();
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                return l0Var;
            }
        }
        return null;
    }

    public final synchronized void a(Context context, String server, String run, String type) {
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(run, "run");
        kotlin.jvm.internal.m.f(type, "type");
        e(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            context.getApplicationContext().getSharedPreferences("server_run_marker_v1", 0).edit().putString("active", new l0(server, run, jCurrentTimeMillis, b(context), 113, jCurrentTimeMillis, type).b()).commit();
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public final synchronized void c(Context context, String run) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(run, "run");
        k0 k0Var = (k0) f37387b.getValue();
        if (k0Var != null) {
            if (!kotlin.jvm.internal.m.a(k0Var.f37341b, run)) {
                k0Var = null;
            }
            if (k0Var != null) {
                String server = k0Var.f37340a;
                String run2 = k0Var.f37341b;
                i0 code = k0Var.f37342c;
                long j = k0Var.f37343d;
                int i4 = k0Var.f37344e;
                Boolean bool = k0Var.f37346g;
                kotlin.jvm.internal.m.f(server, "server");
                kotlin.jvm.internal.m.f(run2, "run");
                kotlin.jvm.internal.m.f(code, "code");
                k0 k0Var2 = new k0(server, run2, code, j, i4, true, bool);
                try {
                    context.getApplicationContext().getSharedPreferences("server_run_marker_v1", 0).edit().putString("last", k0Var2.a()).apply();
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                h1 h1Var = f37387b;
                h1Var.getClass();
                h1Var.k(null, k0Var2);
            }
        }
    }

    public final synchronized void d(Context context, String run, boolean z2) {
        Object objI;
        i0 i0Var;
        i0 i0Var2;
        kotlin.jvm.internal.m.f(run, "run");
        try {
            objI = context.getApplicationContext().getSharedPreferences("server_run_marker_v1", 0);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) objI;
        if (sharedPreferences == null) {
            return;
        }
        l0 l0VarP = c.p(sharedPreferences.getString("active", null));
        if (l0VarP != null) {
            if (!kotlin.jvm.internal.m.a(l0VarP.f37357b, run)) {
                l0VarP = null;
            }
            if (l0VarP != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = l0VarP.f37356a;
                String str2 = l0VarP.f37357b;
                i0 i0Var3 = l0VarP.f37365k;
                if (i0Var3 == null) {
                    x9.b0 b0Var = i0.f37325a;
                    boolean z8 = l0VarP.j > 0;
                    b0Var.getClass();
                    if (z2) {
                        i0Var2 = z8 ? i0.E : i0.F;
                    } else {
                        i0Var2 = i0.f37326b;
                    }
                    i0Var = i0Var2;
                } else {
                    i0Var = i0Var3;
                }
                k0 k0Var = new k0(str, str2, i0Var, jCurrentTimeMillis, l0VarP.f37363h, false, i0Var3 != null ? l0VarP.f37367m : null);
                try {
                    sharedPreferences.edit().putString("last", k0Var.a()).remove("active").commit();
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                h1 h1Var = f37387b;
                h1Var.getClass();
                h1Var.k(null, k0Var);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0102 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:13:0x0016, B:17:0x002e, B:19:0x0045, B:23:0x004c, B:25:0x0058, B:27:0x0064, B:36:0x007e, B:39:0x0083, B:44:0x009e, B:47:0x00a9, B:49:0x00b3, B:52:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00cc, B:59:0x00ce, B:61:0x00d4, B:66:0x00e7, B:68:0x00f0, B:80:0x0110, B:82:0x011a, B:87:0x012d, B:89:0x0159, B:91:0x015d, B:93:0x0161, B:95:0x0165, B:115:0x01d3, B:116:0x01e0, B:112:0x01cc, B:75:0x0102, B:81:0x0115, B:43:0x009a, B:35:0x007a, B:101:0x0175, B:104:0x017c, B:110:0x01c8, B:100:0x0171, B:97:0x0169, B:40:0x0086, B:32:0x0070), top: B:129:0x0016, outer: #1, inners: #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0115 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:13:0x0016, B:17:0x002e, B:19:0x0045, B:23:0x004c, B:25:0x0058, B:27:0x0064, B:36:0x007e, B:39:0x0083, B:44:0x009e, B:47:0x00a9, B:49:0x00b3, B:52:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00cc, B:59:0x00ce, B:61:0x00d4, B:66:0x00e7, B:68:0x00f0, B:80:0x0110, B:82:0x011a, B:87:0x012d, B:89:0x0159, B:91:0x015d, B:93:0x0161, B:95:0x0165, B:115:0x01d3, B:116:0x01e0, B:112:0x01cc, B:75:0x0102, B:81:0x0115, B:43:0x009a, B:35:0x007a, B:101:0x0175, B:104:0x017c, B:110:0x01c8, B:100:0x0171, B:97:0x0169, B:40:0x0086, B:32:0x0070), top: B:129:0x0016, outer: #1, inners: #2, #4, #5 }] */
    public final synchronized k0 e(Context context) {
        Object objI;
        Object objI2;
        boolean z2;
        String str;
        long j;
        Long lValueOf;
        long jCurrentTimeMillis;
        Object objI3;
        kotlin.jvm.internal.m.f(context, "context");
        if (f37389d) {
            return f37390e;
        }
        f37389d = true;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("server_run_marker_v1", 0);
            boolean z8 = sharedPreferences.getInt("seenApp", 0) != 113;
            SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("server_diagnostics_v1", 0);
            k0 k0VarO = c.o(sharedPreferences.getString("last", null));
            String str2 = k0VarO != null ? k0VarO.f37341b : null;
            l0 l0VarP = c.p(sharedPreferences.getString("active", null));
            if (l0VarP == null && ((l0VarP = c.l(sharedPreferences2.getString("activeRun", null))) == null || kotlin.jvm.internal.m.a(l0VarP.f37357b, str2))) {
                l0VarP = null;
            }
            if (l0VarP != null) {
                try {
                    Object obj = b.f37246a;
                    objI = b.b(context, l0VarP.f37359d);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                a aVar = (a) objI;
                try {
                    objI2 = Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = 0L;
                }
                long jLongValue = ((Number) objI2).longValue();
                Integer numValueOf = aVar != null ? Integer.valueOf(aVar.f37235a) : null;
                long j10 = aVar != null ? aVar.f37241g : 0L;
                int iB = b(context);
                int i4 = aVar != null ? aVar.f37237c : 0;
                Object obj2 = b.f37246a;
                try {
                    z2 = Build.VERSION.SDK_INT >= 30 && ActivityManager.isLowMemoryKillReportSupported();
                } catch (Exception unused) {
                }
                l0 l0Var = l0VarP;
                str = null;
                i0 i0VarK = c.k(new s0(l0Var, numValueOf, j10, iB, jLongValue, z8, i4, z2));
                if (aVar != null) {
                    long j11 = aVar.f37241g;
                    lValueOf = Long.valueOf(j11);
                    if (j11 <= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        j = l0Var.f37362g;
                        lValueOf = Long.valueOf(j);
                        if (j > 0) {
                            lValueOf = null;
                        }
                        if (lValueOf == null) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                    }
                    jCurrentTimeMillis = lValueOf.longValue();
                } else {
                    j = l0Var.f37362g;
                    lValueOf = Long.valueOf(j);
                    if (j > 0) {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        jCurrentTimeMillis = lValueOf.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                }
                long j12 = jCurrentTimeMillis;
                String str3 = l0Var.f37356a;
                String str4 = l0Var.f37357b;
                int i10 = l0Var.f37363h;
                Boolean bool = l0Var.f37367m;
                i0 i0Var = l0Var.f37365k;
                k0 k0Var = new k0(str3, str4, i0VarK, j12, i10, false, (i0Var == null || i0Var != i0VarK) ? null : bool);
                f37390e = k0Var;
                sharedPreferences.edit().putString("last", k0Var.a()).remove("active").commit();
                if (i0VarK == i0.E || i0VarK == i0.F || i0VarK == i0.H || i0VarK == i0.J || i0VarK == i0.M) {
                    try {
                        try {
                            objI3 = xe.k.valueOf(l0Var.f37366l);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        Object obj3 = xe.k.f35996b;
                        if (objI3 instanceof vf.h) {
                            objI3 = obj3;
                        }
                        xe.k kVar = (xe.k) objI3;
                        a8.g gVar = ff.f.f21752a;
                        ff.f.n(new xe.g(l0Var.f37356a, "", kVar, 0, 0, 0, 0, null, null, null, false, false, false, null, null, null, null, null, null, null, null, -20, 63), "UNCLEAN_EXIT", kotlin.jvm.internal.m.a(l0Var.f37358c, "RUNNING") ? "RUNNING" : "START_JVM", 0);
                    } catch (Throwable th5) {
                        n5.i(th5);
                    }
                }
            } else {
                str = null;
            }
            if (z8) {
                sharedPreferences.edit().putInt("seenApp", 113).commit();
            }
            f37387b.j(c.o(sharedPreferences.getString("last", str)));
        } catch (Throwable th6) {
            n5.i(th6);
        }
        return f37390e;
    }
}
