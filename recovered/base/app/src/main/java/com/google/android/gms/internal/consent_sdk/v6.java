package com.google.android.gms.internal.consent_sdk;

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
public abstract class v6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f16126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f16127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u6 f16128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f16129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f16130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f16131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f16132g;

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    static {
        boolean z2;
        boolean z8;
        u6 u6Var;
        Unsafe unsafeI = i();
        f16126a = unsafeI;
        int i4 = h5.f15961a;
        f16127b = Memory.class;
        Class cls = Long.TYPE;
        boolean zO = o(cls);
        Class cls2 = Integer.TYPE;
        boolean zO2 = o(cls2);
        u6 s6Var = null;
        if (unsafeI != null) {
            if (zO) {
                s6Var = new t6(unsafeI);
            } else if (zO2) {
                s6Var = new s6(unsafeI);
            }
        }
        f16128c = s6Var;
        if (s6Var == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls3 = s6Var.f16118a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Throwable th2) {
                Logger.getLogger(v6.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        f16129d = z2;
        u6 u6Var2 = f16128c;
        if (u6Var2 == null) {
            z8 = false;
        } else {
            try {
                Class<?> cls4 = u6Var2.f16118a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z8 = true;
            } catch (Throwable th3) {
                Logger.getLogger(v6.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z8 = false;
            }
        }
        f16130e = z8;
        f16131f = p(byte[].class);
        p(boolean[].class);
        a(boolean[].class);
        p(int[].class);
        a(int[].class);
        p(long[].class);
        a(long[].class);
        p(float[].class);
        a(float[].class);
        p(double[].class);
        a(double[].class);
        p(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (u6Var = f16128c) != null) {
            u6Var.f16118a.objectFieldOffset(fieldB);
        }
        f16132g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Class cls) {
        if (f16130e) {
            f16128c.f16118a.arrayIndexScale(cls);
        }
    }

    public static Field b() {
        Field declaredField;
        Field declaredField2;
        int i4 = h5.f15961a;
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

    public static void c(Object obj, long j, byte b10) {
        Unsafe unsafe = f16128c.f16118a;
        long j10 = (-4) & j;
        int i4 = unsafe.getInt(obj, j10);
        int i10 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b10) << i10) | (i4 & (~(255 << i10))));
    }

    public static void d(Object obj, long j, byte b10) {
        Unsafe unsafe = f16128c.f16118a;
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b10) << i4) | (unsafe.getInt(obj, j10) & (~(255 << i4))));
    }

    public static int e(Object obj, long j) {
        return f16128c.f16118a.getInt(obj, j);
    }

    public static long f(Object obj, long j) {
        return f16128c.f16118a.getLong(obj, j);
    }

    public static Object g(Class cls) {
        try {
            return f16126a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static Object h(Object obj, long j) {
        return f16128c.f16118a.getObject(obj, j);
    }

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new r6());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(Object obj, long j, int i4) {
        f16128c.f16118a.putInt(obj, j, i4);
    }

    public static void k(Object obj, long j, long j10) {
        f16128c.f16118a.putLong(obj, j, j10);
    }

    public static void l(Object obj, long j, Object obj2) {
        f16128c.f16118a.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean m(Object obj, long j) {
        return ((byte) ((f16128c.f16118a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean n(Object obj, long j) {
        return ((byte) ((f16128c.f16118a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean o(Class cls) {
        int i4 = h5.f15961a;
        try {
            Class cls2 = f16127b;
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

    public static int p(Class cls) {
        if (f16130e) {
            return f16128c.f16118a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
