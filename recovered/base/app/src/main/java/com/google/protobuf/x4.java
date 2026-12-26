package com.google.protobuf;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f18648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f18649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w4 f18650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f18651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f18652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f18653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f18654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f18655h;

    static {
        Unsafe unsafeL = l();
        f18648a = unsafeL;
        f18649b = c.f18410a;
        boolean zH = h(Long.TYPE);
        boolean zH2 = h(Integer.TYPE);
        w4 v4Var = null;
        if (unsafeL != null) {
            if (!c.a()) {
                v4Var = new v4(unsafeL);
            } else if (zH) {
                v4Var = new u4(unsafeL, 1);
            } else if (zH2) {
                v4Var = new u4(unsafeL, 0);
            }
        }
        f18650c = v4Var;
        f18651d = v4Var == null ? false : v4Var.x();
        f18652e = v4Var == null ? false : v4Var.w();
        f18653f = d(byte[].class);
        d(boolean[].class);
        e(boolean[].class);
        d(int[].class);
        e(int[].class);
        d(long[].class);
        e(long[].class);
        d(float[].class);
        e(float[].class);
        d(double[].class);
        e(double[].class);
        d(Object[].class);
        e(Object[].class);
        java.lang.reflect.Field fieldF = f();
        f18654g = (fieldF == null || v4Var == null) ? -1L : v4Var.n(fieldF);
        f18655h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(x4.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static long b(ByteBuffer byteBuffer) {
        return f18650c.l(f18654g, byteBuffer);
    }

    public static Object c(Class cls) {
        try {
            return f18648a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int d(Class cls) {
        if (f18652e) {
            return f18650c.a(cls);
        }
        return -1;
    }

    public static void e(Class cls) {
        if (f18652e) {
            f18650c.b(cls);
        }
    }

    public static java.lang.reflect.Field f() {
        java.lang.reflect.Field declaredField;
        java.lang.reflect.Field declaredField2;
        if (c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static void g(long j, byte[] bArr, long j10, long j11) {
        f18650c.c(j, bArr, j10, j11);
    }

    public static boolean h(Class cls) {
        if (!c.a()) {
            return false;
        }
        try {
            Class cls2 = f18649b;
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

    public static byte i(long j, byte[] bArr) {
        return f18650c.g(f18653f + j, bArr);
    }

    public static byte j(long j, Object obj) {
        return (byte) ((f18650c.j((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte k(long j, Object obj) {
        return (byte) ((f18650c.j((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new t4());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(byte b10, long j) {
        f18650c.p(b10, j);
    }

    public static void n(byte[] bArr, long j, byte b10) {
        f18650c.q(bArr, f18653f + j, b10);
    }

    public static void o(Object obj, long j, byte b10) {
        long j10 = (-4) & j;
        int iJ = f18650c.j(j10, obj);
        int i4 = ((~((int) j)) & 3) << 3;
        q(obj, ((255 & b10) << i4) | (iJ & (~(255 << i4))), j10);
    }

    public static void p(Object obj, long j, byte b10) {
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        q(obj, ((255 & b10) << i4) | (f18650c.j(j10, obj) & (~(255 << i4))), j10);
    }

    public static void q(Object obj, int i4, long j) {
        f18650c.t(obj, i4, j);
    }

    public static void r(Object obj, long j, long j10) {
        f18650c.u(obj, j, j10);
    }

    public static void s(Object obj, long j, Object obj2) {
        f18650c.v(obj, j, obj2);
    }
}
