package androidx.lifecycle;

import af.k2;
import android.os.Bundle;
import android.view.View;
import cf.sj;
import com.fatfrog.mchost.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import ug.c2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oc.b f1501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zb.d f1502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zb.d f1503c = new zb.d(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n4.d f1504d = new n4.d();

    static {
        int i4 = 3;
        f1501a = new oc.b(i4);
        f1502b = new zb.d(i4);
    }

    public static final void a(z0 z0Var, f5.f registry, p lifecycle) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        r0 r0Var = (r0) z0Var.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (r0Var == null || r0Var.f1499c) {
            return;
        }
        r0Var.l0(lifecycle, registry);
        m(lifecycle, registry);
    }

    public static final r0 b(f5.f registry, p lifecycle, String str, Bundle bundle) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        Bundle bundleA = registry.a(str);
        Class[] clsArr = q0.f1491f;
        r0 r0Var = new r0(str, c(bundleA, bundle));
        r0Var.l0(lifecycle, registry);
        m(lifecycle, registry);
        return r0Var;
    }

    public static q0 c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new q0();
            }
            HashMap map = new HashMap();
            for (String key : bundle2.keySet()) {
                kotlin.jvm.internal.m.e(key, "key");
                map.put(key, bundle2.get(key));
            }
            return new q0(map);
        }
        ClassLoader classLoader = q0.class.getClassLoader();
        kotlin.jvm.internal.m.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = parcelableArrayList.get(i4);
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i4));
        }
        return new q0(linkedHashMap);
    }

    public static final q0 d(l4.c cVar) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        f5.h hVar = (f5.h) cVar.a(f1501a);
        if (hVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        h1 h1Var = (h1) cVar.a(f1502b);
        if (h1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) cVar.a(f1503c);
        String str = (String) cVar.a(n4.d.f28393a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        f5.e eVarB = hVar.getSavedStateRegistry().b();
        u0 u0Var = eVarB instanceof u0 ? (u0) eVarB : null;
        if (u0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = i(h1Var).f1509a;
        q0 q0Var = (q0) linkedHashMap.get(str);
        if (q0Var != null) {
            return q0Var;
        }
        Class[] clsArr = q0.f1491f;
        u0Var.b();
        Bundle bundle2 = u0Var.f1507c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = u0Var.f1507c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = u0Var.f1507c;
        if (bundle5 != null && bundle5.isEmpty()) {
            u0Var.f1507c = null;
        }
        q0 q0VarC = c(bundle3, bundle);
        linkedHashMap.put(str, q0VarC);
        return q0VarC;
    }

    public static final void e(f5.h hVar) {
        o oVarB = hVar.getLifecycle().b();
        if (oVarB != o.f1479b && oVarB != o.f1480c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (hVar.getSavedStateRegistry().b() == null) {
            u0 u0Var = new u0(hVar.getSavedStateRegistry(), (h1) hVar);
            hVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", u0Var);
            hVar.getLifecycle().a(new f5.b(u0Var, 2));
        }
    }

    public static final v f(View view) {
        kotlin.jvm.internal.m.f(view, "<this>");
        return (v) rg.l.D(rg.l.H(rg.l.E(i1.f1460b, view), i1.f1461c));
    }

    public static final h1 g(View view) {
        kotlin.jvm.internal.m.f(view, "<this>");
        return (h1) rg.l.D(rg.l.H(rg.l.E(i1.f1462d, view), i1.f1463e));
    }

    public static final q h(v vVar) {
        kotlin.jvm.internal.m.f(vVar, "<this>");
        p lifecycle = vVar.getLifecycle();
        kotlin.jvm.internal.m.f(lifecycle, "<this>");
        AtomicReference atomicReference = lifecycle.f1486a;
        while (true) {
            q qVar = (q) atomicReference.get();
            if (qVar != null) {
                return qVar;
            }
            c2 c2VarE = ug.e0.e();
            bh.e eVar = ug.p0.f33590a;
            q qVar2 = new q(lifecycle, sj.q(c2VarE, zg.n.f37547a.f34468e));
            do {
                ag.c cVar = null;
                if (atomicReference.compareAndSet(null, qVar2)) {
                    bh.e eVar2 = ug.p0.f33590a;
                    ug.e0.D(qVar2, zg.n.f37547a.f34468e, null, new af.w(qVar2, cVar, 2), 2);
                    return qVar2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final v0 i(h1 h1Var) {
        s0 s0Var = new s0();
        g1 store = h1Var.getViewModelStore();
        l4.c defaultCreationExtras = h1Var instanceof j ? ((j) h1Var).getDefaultViewModelCreationExtras() : l4.a.f26537b;
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
        return (v0) new bf.x0(store, s0Var, defaultCreationExtras).p(kotlin.jvm.internal.d0.a(v0.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final n4.a j(z0 z0Var) {
        n4.a aVar;
        kotlin.jvm.internal.m.f(z0Var, "<this>");
        synchronized (f1504d) {
            aVar = (n4.a) z0Var.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (aVar == null) {
                ag.h hVar = ag.i.f965a;
                try {
                    bh.e eVar = ug.p0.f33590a;
                    hVar = zg.n.f37547a.f34468e;
                } catch (IllegalStateException | vf.f unused) {
                }
                n4.a aVar2 = new n4.a(hVar.plus(ug.e0.e()));
                z0Var.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", aVar2);
                aVar = aVar2;
            }
        }
        return aVar;
    }

    public static final Object k(p pVar, o oVar, kg.e eVar, ag.c cVar) {
        Object objM;
        if (oVar != o.f1479b) {
            return (pVar.b() != o.f1478a && (objM = ug.e0.m(new k2(pVar, oVar, eVar, (ag.c) null), cVar)) == bg.a.f2840a) ? objM : vf.r.f34459a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    public static final void l(View view, v vVar) {
        kotlin.jvm.internal.m.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, vVar);
    }

    public static void m(p pVar, f5.f fVar) {
        o oVarB = pVar.b();
        if (oVarB == o.f1479b || oVarB.compareTo(o.f1481d) >= 0) {
            fVar.d();
        } else {
            pVar.a(new g(pVar, fVar));
        }
    }
}
