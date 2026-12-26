package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f16856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f16857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t2 f16858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f16859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f16860e;

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    static {
        s2 s2Var;
        Unsafe unsafe;
        boolean z2;
        t2 t2Var;
        Unsafe unsafe2;
        Unsafe unsafeF = f();
        f16856a = unsafeF;
        f16857b = e1.f16341a;
        Class cls = Long.TYPE;
        boolean zK = k(cls);
        Class cls2 = Integer.TYPE;
        boolean zK2 = k(cls2);
        if (unsafeF == null) {
            s2Var = null;
        } else if (zK) {
            s2Var = new s2(unsafeF, 1);
        } else if (zK2) {
            s2Var = new s2(unsafeF, 0);
        } else {
            s2Var = null;
        }
        f16858c = s2Var;
        if (s2Var != null && (unsafe2 = s2Var.f16827a) != null) {
            try {
                Class<?> cls3 = unsafe2.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                i();
            } catch (Throwable th2) {
                Logger.getLogger(u2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th2)));
            }
        }
        t2 t2Var2 = f16858c;
        if (t2Var2 == null || (unsafe = t2Var2.f16827a) == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = unsafe.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th3) {
                Logger.getLogger(u2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th3)));
                z2 = false;
            }
        }
        f16859d = z2;
        g(byte[].class);
        g(boolean[].class);
        j(boolean[].class);
        g(int[].class);
        j(int[].class);
        g(long[].class);
        j(long[].class);
        g(float[].class);
        j(float[].class);
        g(double[].class);
        j(double[].class);
        g(Object[].class);
        j(Object[].class);
        Field fieldI = i();
        if (fieldI != null && (t2Var = f16858c) != null) {
            t2Var.f16827a.objectFieldOffset(fieldI);
        }
        f16860e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Object a(Class cls) {
        try {
            return f16856a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void b(Object obj, int i4, long j) {
        f16858c.b(obj, i4, j);
    }

    public static void c(Object obj, long j, long j10) {
        f16858c.e(obj, j, j10);
    }

    public static void d(Object obj, long j, Object obj2) {
        f16858c.f16827a.putObject(obj, j, obj2);
    }

    public static void e(Object obj, long j, boolean z2) {
        byte b10 = z2 ? (byte) 1 : (byte) 0;
        long j10 = (-4) & j;
        int i4 = f16858c.i(j10, obj);
        int i10 = ((~((int) j)) & 3) << 3;
        b(obj, ((255 & b10) << i10) | (i4 & (~(255 << i10))), j10);
    }

    public static Unsafe f() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new v2());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(u2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static void g(Class cls) {
        if (f16859d) {
            f16858c.f16827a.arrayBaseOffset(cls);
        }
    }

    public static void h(Object obj, long j, boolean z2) {
        byte b10 = z2 ? (byte) 1 : (byte) 0;
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        b(obj, ((255 & b10) << i4) | (f16858c.i(j10, obj) & (~(255 << i4))), j10);
    }

    public static Field i() {
        Field declaredField;
        Field declaredField2;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }

    public static void j(Class cls) {
        if (f16859d) {
            f16858c.f16827a.arrayIndexScale(cls);
        }
    }

    public static boolean k(Class cls) {
        try {
            Class cls2 = f16857b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Object l(long j, Object obj) {
        return f16858c.f16827a.getObject(obj, j);
    }
}
