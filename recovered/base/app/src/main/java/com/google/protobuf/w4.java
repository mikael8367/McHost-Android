package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f18623a;

    public w4(Unsafe unsafe) {
        this.f18623a = unsafe;
    }

    public final int a(Class cls) {
        return this.f18623a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f18623a.arrayIndexScale(cls);
    }

    public abstract void c(long j, byte[] bArr, long j10, long j11);

    public abstract void d(byte[] bArr, long j, long j10, long j11);

    public abstract boolean e(long j, Object obj);

    public abstract byte f(long j);

    public abstract byte g(long j, Object obj);

    public abstract double h(long j, Object obj);

    public abstract float i(long j, Object obj);

    public final int j(long j, Object obj) {
        return this.f18623a.getInt(obj, j);
    }

    public abstract long k(long j);

    public final long l(long j, Object obj) {
        return this.f18623a.getLong(obj, j);
    }

    public final Object m(long j, Object obj) {
        return this.f18623a.getObject(obj, j);
    }

    public final long n(java.lang.reflect.Field field) {
        return this.f18623a.objectFieldOffset(field);
    }

    public abstract void o(Object obj, long j, boolean z2);

    public abstract void p(byte b10, long j);

    public abstract void q(Object obj, long j, byte b10);

    public abstract void r(Object obj, long j, double d10);

    public abstract void s(Object obj, long j, float f10);

    public final void t(Object obj, int i4, long j) {
        this.f18623a.putInt(obj, j, i4);
    }

    public final void u(Object obj, long j, long j10) {
        this.f18623a.putLong(obj, j, j10);
    }

    public final void v(Object obj, long j, Object obj2) {
        this.f18623a.putObject(obj, j, obj2);
    }

    public boolean w() {
        Unsafe unsafe = this.f18623a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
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
            x4.a(th2);
            return false;
        }
    }

    public abstract boolean x();
}
