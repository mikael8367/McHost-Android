package g4;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q.u f22052b = new q.u(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f22053a;

    public v(c0 c0Var) {
        this.f22053a = c0Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        q.u uVar = f22052b;
        q.u uVar2 = (q.u) uVar.get(classLoader);
        if (uVar2 == null) {
            uVar2 = new q.u(0);
            uVar.put(classLoader, uVar2);
        }
        Class cls = (Class) uVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        uVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    public final m a(String str) {
        try {
            return (m) c(this.f22053a.f21943t.f22037f.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e10) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new bb.m(11, s.f0.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }
}
