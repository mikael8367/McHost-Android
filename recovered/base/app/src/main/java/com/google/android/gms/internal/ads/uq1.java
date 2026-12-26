package com.google.android.gms.internal.ads;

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
public abstract class uq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f13661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f13662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xo1 f13663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f13664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f13665e;

    static {
        boolean z2;
        xo1 xo1Var;
        Unsafe unsafeH = h();
        f13661a = unsafeH;
        int i4 = jo1.f9456a;
        f13662b = Memory.class;
        Class cls = Long.TYPE;
        boolean zI = i(cls);
        Class cls2 = Integer.TYPE;
        boolean zI2 = i(cls2);
        xo1 sq1Var = null;
        if (unsafeH != null) {
            if (zI) {
                sq1Var = new tq1(unsafeH);
            } else if (zI2) {
                sq1Var = new sq1(unsafeH);
            }
        }
        f13663c = sq1Var;
        if (sq1Var != null) {
            try {
                Class<?> cls3 = ((Unsafe) sq1Var.f14613a).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                p();
            } catch (Throwable th2) {
                Logger.getLogger(uq1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        xo1 xo1Var2 = f13663c;
        if (xo1Var2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = ((Unsafe) xo1Var2.f14613a).getClass();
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
                Logger.getLogger(uq1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z2 = false;
            }
        }
        f13664d = z2;
        n(byte[].class);
        n(boolean[].class);
        o(boolean[].class);
        n(int[].class);
        o(int[].class);
        n(long[].class);
        o(long[].class);
        n(float[].class);
        o(float[].class);
        n(double[].class);
        o(double[].class);
        n(Object[].class);
        o(Object[].class);
        Field fieldP = p();
        if (fieldP != null && (xo1Var = f13663c) != null) {
            ((Unsafe) xo1Var.f14613a).objectFieldOffset(fieldP);
        }
        f13665e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Object a(Class cls) {
        try {
            return f13661a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b(long j, Object obj) {
        return ((Unsafe) f13663c.f14613a).getInt(obj, j);
    }

    public static void c(Object obj, int i4, long j) {
        ((Unsafe) f13663c.f14613a).putInt(obj, j, i4);
    }

    public static long d(Object obj, long j) {
        return ((Unsafe) f13663c.f14613a).getLong(obj, j);
    }

    public static void e(Object obj, long j, long j10) {
        ((Unsafe) f13663c.f14613a).putLong(obj, j, j10);
    }

    public static Object f(long j, Object obj) {
        return ((Unsafe) f13663c.f14613a).getObject(obj, j);
    }

    public static void g(Object obj, long j, Object obj2) {
        ((Unsafe) f13663c.f14613a).putObject(obj, j, obj2);
    }

    public static Unsafe h() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new rq1());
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
            Logger.getLogger(uq1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean i(Class cls) {
        int i4 = jo1.f9456a;
        try {
            Class cls2 = f13662b;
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

    public static /* synthetic */ boolean j(long j, Object obj) {
        return ((byte) ((((Unsafe) f13663c.f14613a).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ boolean k(long j, Object obj) {
        return ((byte) ((((Unsafe) f13663c.f14613a).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ void l(Object obj, long j, boolean z2) {
        Unsafe unsafe = (Unsafe) f13663c.f14613a;
        long j10 = (-4) & j;
        int i4 = unsafe.getInt(obj, j10);
        int i10 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j10, ((z2 ? 1 : 0) << i10) | ((~(255 << i10)) & i4));
    }

    public static /* synthetic */ void m(Object obj, long j, boolean z2) {
        Unsafe unsafe = (Unsafe) f13663c.f14613a;
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j10, ((z2 ? 1 : 0) << i4) | ((~(255 << i4)) & unsafe.getInt(obj, j10)));
    }

    public static void n(Class cls) {
        if (f13664d) {
            ((Unsafe) f13663c.f14613a).arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f13664d) {
            ((Unsafe) f13663c.f14613a).arrayIndexScale(cls);
        }
    }

    public static Field p() {
        Field declaredField;
        Field declaredField2;
        int i4 = jo1.f9456a;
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
}
