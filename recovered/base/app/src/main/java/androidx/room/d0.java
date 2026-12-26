package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import cf.rc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f1580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f1585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f1586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s5.l f1587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1588i;
    public final f0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g0 f1590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f1591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashSet f1592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f1593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1596r;

    public d0(Context context, Class cls, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f1583d = new ArrayList();
        this.f1584e = new ArrayList();
        this.j = f0.f1607a;
        this.f1589k = -1L;
        g0 g0Var = new g0();
        g0Var.f1618a = new LinkedHashMap();
        this.f1590l = g0Var;
        this.f1591m = new LinkedHashSet();
        this.f1592n = new LinkedHashSet();
        this.f1593o = new ArrayList();
        this.f1594p = true;
        this.f1596r = true;
        this.f1580a = kotlin.jvm.internal.d0.a(cls);
        this.f1581b = context;
        this.f1582c = str;
    }

    public final void a(c5.a... aVarArr) {
        for (c5.a aVar : aVarArr) {
            Integer numValueOf = Integer.valueOf(aVar.f2967a);
            LinkedHashSet linkedHashSet = this.f1592n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(aVar.f2968b));
        }
        c5.a[] migrations = (c5.a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        g0 g0Var = this.f1590l;
        g0Var.getClass();
        kotlin.jvm.internal.m.f(migrations, "migrations");
        for (c5.a aVar2 : migrations) {
            g0Var.a(aVar2);
        }
    }

    public final m0 b() {
        String name;
        String str;
        Executor executor = this.f1585f;
        if (executor == null && this.f1586g == null) {
            i3.d dVar = n.a.f28267g;
            this.f1586g = dVar;
            this.f1585f = dVar;
        } else if (executor != null && this.f1586g == null) {
            this.f1586g = executor;
        } else if (executor == null) {
            this.f1585f = this.f1586g;
        }
        LinkedHashSet migrationStartAndEndVersions = this.f1592n;
        kotlin.jvm.internal.m.f(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        LinkedHashSet migrationsNotRequiredFrom = this.f1591m;
        kotlin.jvm.internal.m.f(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (!migrationStartAndEndVersions.isEmpty()) {
            Iterator it = migrationStartAndEndVersions.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(l.c.e(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ").toString());
                }
            }
        }
        h5.b bVar = this.f1587h;
        if (bVar == null) {
            bVar = new oc.b(24);
        }
        h5.b bVar2 = bVar;
        if (this.f1589k > 0) {
            if (this.f1582c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z2 = this.f1588i;
        f0 f0Var = this.j;
        f0Var.getClass();
        Context context = this.f1581b;
        kotlin.jvm.internal.m.f(context, "context");
        if (f0Var == f0.f1607a) {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            f0Var = (activityManager == null || activityManager.isLowRamDevice()) ? f0.f1608b : f0.f1609c;
        }
        f0 f0Var2 = f0Var;
        Executor executor2 = this.f1585f;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f1586g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        a aVar = new a(context, this.f1582c, bVar2, this.f1590l, this.f1583d, z2, f0Var2, executor2, executor3, null, this.f1594p, this.f1595q, migrationsNotRequiredFrom, null, null, null, this.f1584e, this.f1593o, false, null, null);
        aVar.f1557v = this.f1596r;
        Class clsO = rc.o(this.f1580a);
        Package r7 = clsO.getPackage();
        if (r7 == null || (name = r7.getName()) == null) {
            name = "";
        }
        String canonicalName = clsO.getCanonicalName();
        kotlin.jvm.internal.m.c(canonicalName);
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            kotlin.jvm.internal.m.e(canonicalName, "substring(...)");
        }
        String strConcat = sg.r.U(canonicalName, '.', '_').concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + '.' + strConcat;
            }
            Class<?> cls = Class.forName(str, true, clsO.getClassLoader());
            kotlin.jvm.internal.m.d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            m0 m0Var = (m0) cls.getDeclaredConstructor(null).newInstance(null);
            m0Var.init(aVar);
            return m0Var;
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("Cannot find implementation for " + clsO.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot access the constructor " + clsO.getCanonicalName(), e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Failed to create an instance of " + clsO.getCanonicalName(), e12);
        }
    }
}
