package androidx.lifecycle;

import android.app.Application;
import cf.jg;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b1 f1427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.b f1428d = new oc.b(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f1429b;

    public b1(Application application) {
        this.f1429b = application;
    }

    public final z0 a(Class cls, Application application) {
        if (!a.class.isAssignableFrom(cls)) {
            return super.create(cls);
        }
        try {
            z0 z0Var = (z0) cls.getConstructor(Application.class).newInstance(application);
            kotlin.jvm.internal.m.e(z0Var, "{\n                try {\n…          }\n            }");
            return z0Var;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException("Cannot create an instance of " + cls, e13);
        }
    }

    @Override // androidx.lifecycle.d1, androidx.lifecycle.c1
    public final z0 create(Class modelClass, l4.c extras) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        kotlin.jvm.internal.m.f(extras, "extras");
        if (this.f1429b != null) {
            return create(modelClass);
        }
        Application application = (Application) extras.a(f1428d);
        if (application != null) {
            return a(modelClass, application);
        }
        if (a.class.isAssignableFrom(modelClass)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return jg.k(modelClass);
    }

    @Override // androidx.lifecycle.d1, androidx.lifecycle.c1
    public final z0 create(Class modelClass) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        Application application = this.f1429b;
        if (application != null) {
            return a(modelClass, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
