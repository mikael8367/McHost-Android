package r4;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.lifecycle.c1;
import androidx.lifecycle.g1;
import androidx.lifecycle.h1;
import androidx.lifecycle.t0;
import androidx.lifecycle.w0;
import cf.j5;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.lifecycle.v, h1, androidx.lifecycle.j, f5.h {
    public final Bundle C;
    public final androidx.lifecycle.x D = new androidx.lifecycle.x(this);
    public final f5.g E = new f5.g(this);
    public boolean F;
    public androidx.lifecycle.o G;
    public final w0 H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f31339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f31340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.o f31341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f31342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31343f;

    public k(Context context, v vVar, Bundle bundle, androidx.lifecycle.o oVar, p pVar, String str, Bundle bundle2) {
        this.f31338a = context;
        this.f31339b = vVar;
        this.f31340c = bundle;
        this.f31341d = oVar;
        this.f31342e = pVar;
        this.f31343f = str;
        this.C = bundle2;
        vf.k kVarZ = j5.z(new j(this, 0));
        j5.z(new j(this, 1));
        this.G = androidx.lifecycle.o.f1479b;
        this.H = (w0) kVarZ.getValue();
    }

    public final Bundle a() {
        Bundle bundle = this.f31340c;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void b(androidx.lifecycle.o maxState) {
        kotlin.jvm.internal.m.f(maxState, "maxState");
        this.G = maxState;
        c();
    }

    public final void c() {
        if (!this.F) {
            f5.g gVar = this.E;
            gVar.a();
            this.F = true;
            if (this.f31342e != null) {
                t0.e(this);
            }
            gVar.b(this.C);
        }
        int iOrdinal = this.f31341d.ordinal();
        int iOrdinal2 = this.G.ordinal();
        androidx.lifecycle.x xVar = this.D;
        if (iOrdinal < iOrdinal2) {
            xVar.h(this.f31341d);
        } else {
            xVar.h(this.G);
        }
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof k)) {
            k kVar = (k) obj;
            Bundle bundle = kVar.f31340c;
            if (kotlin.jvm.internal.m.a(this.f31343f, kVar.f31343f) && kotlin.jvm.internal.m.a(this.f31339b, kVar.f31339b) && kotlin.jvm.internal.m.a(this.D, kVar.D) && kotlin.jvm.internal.m.a(this.E.f21603b, kVar.E.f21603b)) {
                Bundle bundle2 = this.f31340c;
                if (kotlin.jvm.internal.m.a(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!kotlin.jvm.internal.m.a(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.j
    public final l4.c getDefaultViewModelCreationExtras() {
        l4.d dVar = new l4.d(0);
        Context context = this.f31338a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = dVar.f26538a;
        if (application != null) {
            linkedHashMap.put(b1.f1428d, application);
        }
        linkedHashMap.put(t0.f1501a, this);
        linkedHashMap.put(t0.f1502b, this);
        Bundle bundleA = a();
        if (bundleA != null) {
            linkedHashMap.put(t0.f1503c, bundleA);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.j
    public final c1 getDefaultViewModelProviderFactory() {
        return this.H;
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.D;
    }

    @Override // f5.h
    public final f5.f getSavedStateRegistry() {
        return this.E.f21603b;
    }

    @Override // androidx.lifecycle.h1
    public final g1 getViewModelStore() {
        if (!this.F) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.D.f1519d == androidx.lifecycle.o.f1478a) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        p pVar = this.f31342e;
        if (pVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String backStackEntryId = this.f31343f;
        kotlin.jvm.internal.m.f(backStackEntryId, "backStackEntryId");
        LinkedHashMap linkedHashMap = pVar.f31363a;
        g1 g1Var = (g1) linkedHashMap.get(backStackEntryId);
        if (g1Var != null) {
            return g1Var;
        }
        g1 g1Var2 = new g1();
        linkedHashMap.put(backStackEntryId, g1Var2);
        return g1Var2;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f31339b.hashCode() + (this.f31343f.hashCode() * 31);
        Bundle bundle = this.f31340c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i4 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i4 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.E.f21603b.hashCode() + ((this.D.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k.class.getSimpleName());
        sb2.append("(" + this.f31343f + ')');
        sb2.append(" destination=");
        sb2.append(this.f31339b);
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "sb.toString()");
        return string;
    }
}
