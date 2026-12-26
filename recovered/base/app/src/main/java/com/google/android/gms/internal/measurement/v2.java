package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f17704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f17705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u2 f17706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f17707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f17708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f17709f;

    static {
        boolean z2;
        u2 u2Var;
        Unsafe unsafeL = l();
        f17704a = unsafeL;
        int i4 = n0.f17470a;
        f17705b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM = m(cls);
        Class cls2 = Integer.TYPE;
        boolean zM2 = m(cls2);
        u2 s2Var = null;
        if (unsafeL != null) {
            if (zM) {
                s2Var = new t2(unsafeL);
            } else if (zM2) {
                s2Var = new s2(unsafeL);
            }
        }
        f17706c = s2Var;
        if (s2Var != null) {
            try {
                Class<?> cls3 = ((Unsafe) s2Var.f17679a).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                a();
            } catch (Throwable th2) {
                Logger.getLogger(v2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        u2 u2Var2 = f17706c;
        if (u2Var2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = ((Unsafe) u2Var2.f17679a).getClass();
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
                Logger.getLogger(v2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z2 = false;
            }
        }
        f17707d = z2;
        f17708e = p(byte[].class);
        p(boolean[].class);
        q(boolean[].class);
        p(int[].class);
        q(int[].class);
        p(long[].class);
        q(long[].class);
        p(float[].class);
        q(float[].class);
        p(double[].class);
        q(double[].class);
        p(Object[].class);
        q(Object[].class);
        Field fieldA = a();
        if (fieldA != null && (u2Var = f17706c) != null) {
            ((Unsafe) u2Var.f17679a).objectFieldOffset(fieldA);
        }
        f17709f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Field a() {
        Field declaredField;
        Field declaredField2;
        int i4 = n0.f17470a;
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

    public static void b(Object obj, long j, byte b10) {
        Unsafe unsafe = (Unsafe) f17706c.f17679a;
        long j10 = (-4) & j;
        int i4 = unsafe.getInt(obj, j10);
        int i10 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b10) << i10) | (i4 & (~(255 << i10))));
    }

    public static void c(Object obj, long j, byte b10) {
        Unsafe unsafe = (Unsafe) f17706c.f17679a;
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b10) << i4) | (unsafe.getInt(obj, j10) & (~(255 << i4))));
    }

    public static Object d(Class cls) {
        try {
            return f17704a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(Object obj, long j) {
        return ((Unsafe) f17706c.f17679a).getInt(obj, j);
    }

    public static void f(Object obj, int i4, long j) {
        ((Unsafe) f17706c.f17679a).putInt(obj, j, i4);
    }

    public static long g(long j, Object obj) {
        return ((Unsafe) f17706c.f17679a).getLong(obj, j);
    }

    public static void h(Object obj, long j, long j10) {
        ((Unsafe) f17706c.f17679a).putLong(obj, j, j10);
    }

    public static Object i(long j, Object obj) {
        return ((Unsafe) f17706c.f17679a).getObject(obj, j);
    }

    public static void j(Object obj, long j, Object obj2) {
        ((Unsafe) f17706c.f17679a).putObject(obj, j, obj2);
    }

    public static void k(byte[] bArr, long j, byte b10) {
        f17706c.b(bArr, f17708e + j, b10);
    }

    public static Unsafe l() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2());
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
            Logger.getLogger(v2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean m(Class cls) {
        int i4 = n0.f17470a;
        try {
            Class cls2 = f17705b;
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

    public static /* synthetic */ boolean n(Object obj, long j) {
        return ((byte) ((((Unsafe) f17706c.f17679a).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ boolean o(Object obj, long j) {
        return ((byte) ((((Unsafe) f17706c.f17679a).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static int p(Class cls) {
        if (f17707d) {
            return ((Unsafe) f17706c.f17679a).arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void q(Class cls) {
        if (f17707d) {
            ((Unsafe) f17706c.f17679a).arrayIndexScale(cls);
        }
    }
}
