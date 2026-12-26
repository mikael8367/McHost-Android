package ra;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import bb.p;
import cb.l;
import cf.j5;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import com.unity3d.ads.metadata.MediationMetaData;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f31524k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final q.e f31525l = new q.e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f31528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bb.h f31529d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f31532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bc.b f31533h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f31530e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f31531f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f31534i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public e(Context context, String str, h hVar) {
        ?? arrayList;
        int i4 = 0;
        this.f31526a = context;
        z.e(str);
        this.f31527b = str;
        this.f31528c = hVar;
        a aVar = FirebaseInitProvider.f18382a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new bb.d((String) it.next(), i4));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        l lVar = l.f3122a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i10 = 1;
        arrayList3.add(new bb.d(new FirebaseCommonRegistrar(), i10));
        arrayList3.add(new bb.d(new ExecutorsRegistrar(), i10));
        arrayList4.add(bb.b.c(context, Context.class, new Class[0]));
        arrayList4.add(bb.b.c(this, e.class, new Class[0]));
        arrayList4.add(bb.b.c(hVar, h.class, new Class[0]));
        zb.d dVar = new zb.d(22);
        if (j5.x(context) && FirebaseInitProvider.f18383b.get()) {
            arrayList4.add(bb.b.c(aVar, a.class, new Class[0]));
        }
        bb.h hVar2 = new bb.h(arrayList3, arrayList4, dVar);
        this.f31529d = hVar2;
        Trace.endSection();
        this.f31532g = new p(new bb.g(i10, this, context));
        this.f31533h = hVar2.c(zb.c.class);
        b bVar = new b(this);
        a();
        if (this.f31530e.get()) {
            com.google.android.gms.common.api.internal.c.f5979e.f5980a.get();
        }
        this.f31534i.add(bVar);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f31524k) {
            try {
                for (e eVar : (q.d) f31525l.values()) {
                    eVar.a();
                    arrayList.add(eVar.f31527b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static e d() {
        e eVar;
        synchronized (f31524k) {
            try {
                eVar = (e) f31525l.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + b9.b.g() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((zb.c) eVar.f31533h.get()).a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public static e e(String str) {
        e eVar;
        String str2;
        synchronized (f31524k) {
            try {
                eVar = (e) f31525l.get(str.trim());
                if (eVar == null) {
                    ArrayList arrayListC = c();
                    if (arrayListC.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListC);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((zb.c) eVar.f31533h.get()).a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public static e h(Context context) {
        synchronized (f31524k) {
            try {
                if (f31525l.containsKey("[DEFAULT]")) {
                    return d();
                }
                h hVarA = h.a(context);
                if (hVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return i(context, hVarA);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static e i(Context context, h hVar) {
        e eVar;
        AtomicReference atomicReference = c.f31521a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = c.f31521a;
            if (atomicReference2.get() == null) {
                c cVar = new c();
                do {
                    if (atomicReference2.compareAndSet(null, cVar)) {
                        com.google.android.gms.common.api.internal.c.b(application);
                        com.google.android.gms.common.api.internal.c.f5979e.a(cVar);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f31524k) {
            q.e eVar2 = f31525l;
            z.j("FirebaseApp name [DEFAULT] already exists!", !eVar2.containsKey("[DEFAULT]"));
            z.i(context, "Application context cannot be null.");
            eVar = new e(context, "[DEFAULT]", hVar);
            eVar2.put("[DEFAULT]", eVar);
        }
        eVar.g();
        return eVar;
    }

    public final void a() {
        z.j("FirebaseApp was deleted", !this.f31531f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.f31529d.a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        eVar.a();
        return this.f31527b.equals(eVar.f31527b);
    }

    public final String f() {
        StringBuilder sb2 = new StringBuilder();
        a();
        sb2.append(b9.b.f(this.f31527b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        a();
        sb2.append(b9.b.f(this.f31528c.f31541b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    public final void g() {
        HashMap map;
        if (!j5.x(this.f31526a)) {
            StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb2.append(this.f31527b);
            Log.i("FirebaseApp", sb2.toString());
            Context context = this.f31526a;
            AtomicReference atomicReference = d.f31522b;
            if (atomicReference.get() == null) {
                d dVar = new d(context);
                while (!atomicReference.compareAndSet(null, dVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb3.append(this.f31527b);
        Log.i("FirebaseApp", sb3.toString());
        bb.h hVar = this.f31529d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f31527b);
        AtomicReference atomicReference2 = hVar.f2251f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                ((zb.c) this.f31533h.get()).a();
            }
        }
        synchronized (hVar) {
            map = new HashMap(hVar.f2246a);
        }
        hVar.f(map, zEquals);
        ((zb.c) this.f31533h.get()).a();
    }

    public final int hashCode() {
        return this.f31527b.hashCode();
    }

    public final boolean j() {
        boolean z2;
        a();
        gc.a aVar = (gc.a) this.f31532g.get();
        synchronized (aVar) {
            z2 = aVar.f22230a;
        }
        return z2;
    }

    public final String toString() {
        v vVar = new v(this);
        vVar.a(this.f31527b, MediationMetaData.KEY_NAME);
        vVar.a(this.f31528c, "options");
        return vVar.toString();
    }
}
