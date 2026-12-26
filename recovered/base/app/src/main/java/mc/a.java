package mc;

import cf.t5;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.a f28139d = oc.a.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f28140e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteConfigManager f28141a = RemoteConfigManager.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vc.c f28142b = new vc.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f28143c = w.b();

    public static synchronized a e() {
        try {
            if (f28140e == null) {
                f28140e = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28140e;
    }

    public static boolean l(long j) {
        return j >= 0;
    }

    public static boolean m(String str) {
        if (!str.trim().isEmpty()) {
            for (String str2 : str.split(";")) {
                if (str2.trim().equals("22.0.6")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean n(long j) {
        return j >= 0;
    }

    public static boolean p(double d10) {
        return 0.0d <= d10 && d10 <= 1.0d;
    }

    public final vc.d a(t5 t5Var) {
        w wVar = this.f28143c;
        String strH = t5Var.h();
        if (strH == null) {
            wVar.getClass();
            w.f28165c.a("Key is null when getting boolean value on device cache.");
            return new vc.d();
        }
        if (wVar.f28167a == null) {
            wVar.c(w.a());
            if (wVar.f28167a == null) {
                return new vc.d();
            }
        }
        if (!wVar.f28167a.contains(strH)) {
            return new vc.d();
        }
        try {
            return new vc.d(Boolean.valueOf(wVar.f28167a.getBoolean(strH, false)));
        } catch (ClassCastException e10) {
            w.f28165c.b("Key %s from sharedPreferences has type other than long: %s", strH, e10.getMessage());
            return new vc.d();
        }
    }

    public final vc.d b(t5 t5Var) {
        w wVar = this.f28143c;
        String strH = t5Var.h();
        if (strH == null) {
            wVar.getClass();
            w.f28165c.a("Key is null when getting double value on device cache.");
            return new vc.d();
        }
        if (wVar.f28167a == null) {
            wVar.c(w.a());
            if (wVar.f28167a == null) {
                return new vc.d();
            }
        }
        if (!wVar.f28167a.contains(strH)) {
            return new vc.d();
        }
        try {
            try {
                return new vc.d(Double.valueOf(Double.longBitsToDouble(wVar.f28167a.getLong(strH, 0L))));
            } catch (ClassCastException e10) {
                w.f28165c.b("Key %s from sharedPreferences has type other than double: %s", strH, e10.getMessage());
                return new vc.d();
            }
        } catch (ClassCastException unused) {
            return new vc.d(Double.valueOf(Float.valueOf(wVar.f28167a.getFloat(strH, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)).doubleValue()));
        }
    }

    public final vc.d c(t5 t5Var) {
        w wVar = this.f28143c;
        String strH = t5Var.h();
        if (strH == null) {
            wVar.getClass();
            w.f28165c.a("Key is null when getting long value on device cache.");
            return new vc.d();
        }
        if (wVar.f28167a == null) {
            wVar.c(w.a());
            if (wVar.f28167a == null) {
                return new vc.d();
            }
        }
        if (!wVar.f28167a.contains(strH)) {
            return new vc.d();
        }
        try {
            return new vc.d(Long.valueOf(wVar.f28167a.getLong(strH, 0L)));
        } catch (ClassCastException e10) {
            w.f28165c.b("Key %s from sharedPreferences has type other than long: %s", strH, e10.getMessage());
            return new vc.d();
        }
    }

    public final vc.d d(t5 t5Var) {
        w wVar = this.f28143c;
        String strH = t5Var.h();
        if (strH == null) {
            wVar.getClass();
            w.f28165c.a("Key is null when getting String value on device cache.");
            return new vc.d();
        }
        if (wVar.f28167a == null) {
            wVar.c(w.a());
            if (wVar.f28167a == null) {
                return new vc.d();
            }
        }
        if (!wVar.f28167a.contains(strH)) {
            return new vc.d();
        }
        try {
            return new vc.d(wVar.f28167a.getString(strH, ""));
        } catch (ClassCastException e10) {
            w.f28165c.b("Key %s from sharedPreferences has type other than String: %s", strH, e10.getMessage());
            return new vc.d();
        }
    }

    public final Boolean f() {
        b bVar;
        synchronized (b.class) {
            try {
                if (b.f28144h == null) {
                    b.f28144h = new b();
                }
                bVar = b.f28144h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        vc.d dVarH = h(bVar);
        return dVarH.b() ? (Boolean) dVarH.a() : Boolean.FALSE;
    }

    public final Boolean g() {
        if (f().booleanValue()) {
            return Boolean.FALSE;
        }
        c cVarR = c.r();
        vc.d dVarA = a(cVarR);
        if (dVarA.b()) {
            return (Boolean) dVarA.a();
        }
        vc.d dVarH = h(cVarR);
        if (dVarH.b()) {
            return (Boolean) dVarH.a();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: ClassCastException -> 0x0034, TryCatch #0 {ClassCastException -> 0x0034, blocks: (B:12:0x001e, B:14:0x0028, B:16:0x002e), top: B:21:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:16:0x002e A[Catch: ClassCastException -> 0x0034, TRY_LEAVE, TryCatch #0 {ClassCastException -> 0x0034, blocks: (B:12:0x001e, B:14:0x0028, B:16:0x002e), top: B:21:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:21:0x001e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final vc.d h(t5 t5Var) {
        boolean z2;
        vc.c cVar = this.f28142b;
        String strJ = t5Var.j();
        if (strJ != null) {
            z2 = cVar.f34273a.containsKey(strJ);
            if (!z2) {
                return new vc.d();
            }
            try {
                Boolean bool = (Boolean) cVar.f34273a.get(strJ);
                return bool == null ? new vc.d() : new vc.d(bool);
            } catch (ClassCastException e10) {
                vc.c.f34272b.b("Metadata key %s contains type other than boolean: %s", strJ, e10.getMessage());
                return new vc.d();
            }
        }
        cVar.getClass();
        if (!z2) {
            return new vc.d();
        }
        Boolean bool2 = (Boolean) cVar.f34273a.get(strJ);
        if (bool2 == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    public final vc.d i(t5 t5Var) {
        boolean z2;
        Object obj;
        vc.c cVar = this.f28142b;
        String strJ = t5Var.j();
        if (strJ != null) {
            z2 = cVar.f34273a.containsKey(strJ);
            if (!z2) {
                return new vc.d();
            }
            obj = cVar.f34273a.get(strJ);
            if (obj == null) {
                return new vc.d();
            }
            if (obj instanceof Float) {
                return new vc.d(Double.valueOf(((Float) obj).doubleValue()));
            }
            if (obj instanceof Double) {
                return new vc.d((Double) obj);
            }
            vc.c.f34272b.b("Metadata key %s contains type other than double: %s", strJ);
            return new vc.d();
        }
        cVar.getClass();
        if (!z2) {
            return new vc.d();
        }
        obj = cVar.f34273a.get(strJ);
        if (obj == null) {
            return new vc.d();
        }
        if (obj instanceof Float) {
            return new vc.d(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new vc.d((Double) obj);
        }
        vc.c.f34272b.b("Metadata key %s contains type other than double: %s", strJ);
        return new vc.d();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[Catch: ClassCastException -> 0x0036, TryCatch #0 {ClassCastException -> 0x0036, blocks: (B:11:0x001e, B:13:0x0028, B:14:0x002f), top: B:24:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f A[Catch: ClassCastException -> 0x0036, TRY_LEAVE, TryCatch #0 {ClassCastException -> 0x0036, blocks: (B:11:0x001e, B:13:0x0028, B:14:0x002f), top: B:24:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x001e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13, types: [vc.d] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [vc.d] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [vc.d] */
    public final vc.d j(t5 t5Var) {
        boolean z2;
        Integer num;
        vc.c cVar = this.f28142b;
        ?? J = t5Var.j();
        if (J != 0) {
            z2 = cVar.f34273a.containsKey(J);
            if (z2) {
                try {
                    num = (Integer) cVar.f34273a.get(J);
                    if (num == null) {
                        J = new vc.d();
                    } else {
                        J = new vc.d(num);
                    }
                } catch (ClassCastException e10) {
                    vc.c.f34272b.b("Metadata key %s contains type other than int: %s", J, e10.getMessage());
                    J = new vc.d();
                }
            } else {
                J = new vc.d();
            }
            return J.b() ? new vc.d(Long.valueOf(((Integer) J.a()).intValue())) : new vc.d();
        }
        cVar.getClass();
        if (z2) {
            J = new vc.d();
        } else {
            num = (Integer) cVar.f34273a.get(J);
            if (num == null) {
                J = new vc.d();
            } else {
                J = new vc.d(num);
            }
        }
        if (J.b()) {
        }
    }

    public final long k() {
        k kVar;
        synchronized (k.class) {
            try {
                if (k.f28153h == null) {
                    k.f28153h = new k();
                }
                kVar = k.f28153h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        RemoteConfigManager remoteConfigManager = this.f28141a;
        kVar.getClass();
        vc.d dVar = remoteConfigManager.getLong("fpr_rl_time_limit_sec");
        if (dVar.b() && ((Long) dVar.a()).longValue() > 0) {
            this.f28143c.d(((Long) dVar.a()).longValue(), "com.google.firebase.perf.TimeLimitSec");
            return ((Long) dVar.a()).longValue();
        }
        vc.d dVarC = c(kVar);
        if (!dVarC.b() || ((Long) dVarC.a()).longValue() <= 0) {
            return 600L;
        }
        return ((Long) dVarC.a()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    public final boolean o() {
        m mVar;
        boolean zBooleanValue;
        boolean z2;
        l lVar;
        boolean zM;
        Boolean boolG = g();
        if (boolG == null || boolG.booleanValue()) {
            synchronized (m.class) {
                try {
                    if (m.f28155h == null) {
                        m.f28155h = new m();
                    }
                    mVar = m.f28155h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            vc.d dVarA = a(mVar);
            vc.d dVar = this.f28141a.getBoolean("fpr_enabled");
            if (!dVar.b()) {
                zBooleanValue = dVarA.b() ? ((Boolean) dVarA.a()).booleanValue() : true;
            } else if (this.f28141a.isLastFetchFailed()) {
                zBooleanValue = false;
            } else {
                Boolean bool = (Boolean) dVar.a();
                if (!dVarA.b() || dVarA.a() != bool) {
                    this.f28143c.g("com.google.firebase.perf.SdkEnabled", bool.booleanValue());
                }
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue) {
                synchronized (l.class) {
                    try {
                        if (l.f28154h == null) {
                            l.f28154h = new l();
                        }
                        lVar = l.f28154h;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                vc.d dVarD = d(lVar);
                vc.d string = this.f28141a.getString("fpr_disabled_android_versions");
                if (string.b()) {
                    String str = (String) string.a();
                    if (!dVarD.b() || !((String) dVarD.a()).equals(str)) {
                        this.f28143c.f("com.google.firebase.perf.SdkDisabledVersions", str);
                    }
                    zM = m(str);
                } else {
                    zM = dVarD.b() ? m((String) dVarD.a()) : m("");
                }
                if (zM) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }
}
