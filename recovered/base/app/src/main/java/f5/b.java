package f5;

import android.os.Bundle;
import androidx.lifecycle.g1;
import androidx.lifecycle.h1;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v;
import androidx.lifecycle.z0;
import d.o;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.m;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21593b;

    public /* synthetic */ b(Object obj, int i4) {
        this.f21592a = i4;
        this.f21593b = obj;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        switch (this.f21592a) {
            case 0:
                h hVar = (h) this.f21593b;
                if (nVar != n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                vVar.getLifecycle().c(this);
                Bundle bundleA = hVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                int size = stringArrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    String str = stringArrayList.get(i4);
                    i4++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, b.class.getClassLoader()).asSubclass(d.class);
                        m.e(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                m.e(objNewInstance, "{\n                constr…wInstance()\n            }");
                                if (!(hVar instanceof h1)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                g1 viewModelStore = ((h1) hVar).getViewModelStore();
                                f savedStateRegistry = hVar.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f1457a;
                                for (String key : new HashSet(linkedHashMap.keySet())) {
                                    m.f(key, "key");
                                    z0 z0Var = (z0) linkedHashMap.get(key);
                                    m.c(z0Var);
                                    t0.a(z0Var, savedStateRegistry, hVar.getLifecycle());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e10) {
                                throw new RuntimeException(l.c.h("Failed to instantiate ", str2), e10);
                            }
                        } catch (NoSuchMethodException e11) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                        }
                    } catch (ClassNotFoundException e12) {
                        throw new RuntimeException(f0.o("Class ", str2, " wasn't found"), e12);
                    }
                }
                return;
            case 1:
                new HashMap();
                androidx.lifecycle.i[] iVarArr = (androidx.lifecycle.i[]) this.f21593b;
                if (iVarArr.length > 0) {
                    androidx.lifecycle.i iVar = iVarArr[0];
                    throw null;
                }
                if (iVarArr.length <= 0) {
                    return;
                }
                androidx.lifecycle.i iVar2 = iVarArr[0];
                throw null;
            case 2:
                if (nVar != n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nVar).toString());
                }
                vVar.getLifecycle().c(this);
                ((u0) this.f21593b).b();
                return;
            case 3:
                o oVar = (o) this.f21593b;
                o.access$ensureViewModelStore(oVar);
                oVar.getLifecycle().c(this);
                return;
            default:
                if (nVar == n.ON_STOP) {
                    ((g4.m) this.f21593b).getClass();
                    return;
                }
                return;
        }
    }
}
