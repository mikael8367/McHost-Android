package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import cf.jg;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends e1 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f1512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1 f1513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f1514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f1515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f5.f f1516e;

    public w0(Application application, f5.h hVar, Bundle bundle) {
        b1 b1Var;
        this.f1516e = hVar.getSavedStateRegistry();
        this.f1515d = hVar.getLifecycle();
        this.f1514c = bundle;
        this.f1512a = application;
        if (application != null) {
            if (b1.f1427c == null) {
                b1.f1427c = new b1(application);
            }
            b1Var = b1.f1427c;
            kotlin.jvm.internal.m.c(b1Var);
        } else {
            b1Var = new b1(null);
        }
        this.f1513b = b1Var;
    }

    @Override // androidx.lifecycle.e1
    public final void a(z0 z0Var) {
        p pVar = this.f1515d;
        if (pVar != null) {
            f5.f fVar = this.f1516e;
            kotlin.jvm.internal.m.c(fVar);
            t0.a(z0Var, fVar, pVar);
        }
    }

    public final z0 b(Class modelClass, String str) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        p pVar = this.f1515d;
        if (pVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Application application = this.f1512a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? x0.a(modelClass, x0.f1526b) : x0.a(modelClass, x0.f1525a);
        if (constructorA == null) {
            if (application != null) {
                return this.f1513b.create(modelClass);
            }
            if (d1.f1441a == null) {
                d1.f1441a = new d1();
            }
            kotlin.jvm.internal.m.c(d1.f1441a);
            return jg.k(modelClass);
        }
        f5.f fVar = this.f1516e;
        kotlin.jvm.internal.m.c(fVar);
        r0 r0VarB = t0.b(fVar, pVar, str, this.f1514c);
        q0 q0Var = r0VarB.f1498b;
        z0 z0VarB = (!zIsAssignableFrom || application == null) ? x0.b(modelClass, constructorA, q0Var) : x0.b(modelClass, constructorA, application, q0Var);
        z0VarB.addCloseable("androidx.lifecycle.savedstate.vm.tag", r0VarB);
        return z0VarB;
    }

    @Override // androidx.lifecycle.c1
    public final z0 create(Class modelClass, l4.c extras) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        kotlin.jvm.internal.m.f(extras, "extras");
        String str = (String) extras.a(n4.d.f28393a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(t0.f1501a) == null || extras.a(t0.f1502b) == null) {
            if (this.f1515d != null) {
                return b(modelClass, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(b1.f1428d);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? x0.a(modelClass, x0.f1526b) : x0.a(modelClass, x0.f1525a);
        if (constructorA == null) {
            return this.f1513b.create(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? x0.b(modelClass, constructorA, t0.d(extras)) : x0.b(modelClass, constructorA, application, t0.d(extras));
    }

    @Override // androidx.lifecycle.c1
    public final z0 create(Class modelClass) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return b(modelClass, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
