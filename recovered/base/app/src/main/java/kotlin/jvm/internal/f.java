package kotlin.jvm.internal;

import cf.rc;
import cf.th;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements qg.c, e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f26128b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f26129a;

    static {
        List listF = th.F(kg.a.class, kg.c.class, kg.e.class, kg.f.class, kg.g.class, kg.h.class, kg.i.class, kg.j.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, kg.b.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, t0.a.class, kg.d.class);
        ArrayList arrayList = new ArrayList(wf.n.T(listF, 10));
        int i4 = 0;
        for (Object obj : listF) {
            int i10 = i4 + 1;
            if (i4 < 0) {
                th.N();
                throw null;
            }
            arrayList.add(new vf.g((Class) obj, Integer.valueOf(i4)));
            i4 = i10;
        }
        f26128b = wf.z.x0(arrayList);
    }

    public f(Class jClass) {
        m.f(jClass, "jClass");
        this.f26129a = jClass;
    }

    @Override // kotlin.jvm.internal.e
    public final Class a() {
        return this.f26129a;
    }

    public final String b() {
        String strD;
        Class jClass = this.f26129a;
        m.f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        if (!jClass.isArray()) {
            String strD2 = f0.d(jClass.getName());
            return strD2 == null ? jClass.getCanonicalName() : strD2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (strD = f0.d(componentType.getName())) != null) {
            strConcat = strD.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String c() {
        String strF;
        Class jClass = this.f26129a;
        m.f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            if (!jClass.isArray()) {
                String strF2 = f0.f(jClass.getName());
                return strF2 == null ? jClass.getSimpleName() : strF2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (strF = f0.f(componentType.getName())) != null) {
                strConcat = strF.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return sg.k.L0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return sg.k.K0('$', simpleName, simpleName);
        }
        return sg.k.L0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean d(Object obj) {
        Class jClass = this.f26129a;
        m.f(jClass, "jClass");
        Map map = f26128b;
        m.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            return f0.e(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = rc.p(d0.a(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && rc.p(this).equals(rc.p((qg.c) obj));
    }

    public final int hashCode() {
        return rc.p(this).hashCode();
    }

    public final String toString() {
        return this.f26129a.toString() + " (Kotlin reflection is not available)";
    }
}
