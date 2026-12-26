package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f1321a;

    public j1(Unsafe unsafe) {
        this.f1321a = unsafe;
    }

    public final int a(Class cls) {
        return this.f1321a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f1321a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j, Object obj);

    public abstract double d(long j, Object obj);

    public abstract float e(long j, Object obj);

    public final int f(long j, Object obj) {
        return this.f1321a.getInt(obj, j);
    }

    public final long g(long j, Object obj) {
        return this.f1321a.getLong(obj, j);
    }

    public final Object h(long j, Object obj) {
        return this.f1321a.getObject(obj, j);
    }

    public final long i(Field field) {
        return this.f1321a.objectFieldOffset(field);
    }

    public abstract void j(Object obj, long j, boolean z2);

    public abstract void k(Object obj, long j, byte b10);

    public abstract void l(Object obj, long j, double d10);

    public abstract void m(Object obj, long j, float f10);

    public final void n(Object obj, int i4, long j) {
        this.f1321a.putInt(obj, j, i4);
    }

    public final void o(Object obj, long j, long j10) {
        this.f1321a.putLong(obj, j, j10);
    }

    public final void p(Object obj, long j, Object obj2) {
        this.f1321a.putObject(obj, j, obj2);
    }

    public boolean q() {
        Unsafe unsafe = this.f1321a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th2) {
            k1.a(th2);
            return false;
        }
    }

    public abstract boolean r();
}
