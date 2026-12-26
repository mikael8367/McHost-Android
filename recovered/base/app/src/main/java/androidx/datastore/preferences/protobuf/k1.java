package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f1327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f1328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j1 f1329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f1330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f1331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f1332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f1333g;

    static {
        Unsafe unsafeI = i();
        f1327a = unsafeI;
        f1328b = c.f1272a;
        boolean zH = h(Long.TYPE);
        boolean zH2 = h(Integer.TYPE);
        j1 i1Var = null;
        if (unsafeI != null) {
            if (!c.a()) {
                i1Var = new i1(unsafeI);
            } else if (zH) {
                i1Var = new h1(unsafeI, 1);
            } else if (zH2) {
                i1Var = new h1(unsafeI, 0);
            }
        }
        f1329c = i1Var;
        f1330d = i1Var == null ? false : i1Var.r();
        f1331e = i1Var == null ? false : i1Var.q();
        f1332f = e(byte[].class);
        e(boolean[].class);
        f(boolean[].class);
        e(int[].class);
        f(int[].class);
        e(long[].class);
        f(long[].class);
        e(float[].class);
        f(float[].class);
        e(double[].class);
        f(double[].class);
        e(Object[].class);
        f(Object[].class);
        Field fieldG = g();
        if (fieldG != null && i1Var != null) {
            i1Var.i(fieldG);
        }
        f1333g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(k1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static boolean b(long j, Object obj) {
        return ((byte) ((f1329c.f((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static boolean c(long j, Object obj) {
        return ((byte) ((f1329c.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static Object d(Class cls) {
        try {
            return f1327a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(Class cls) {
        if (f1331e) {
            return f1329c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f1331e) {
            f1329c.b(cls);
        }
    }

    public static Field g() {
        Field declaredField;
        Field declaredField2;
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

    public static boolean h(Class cls) {
        if (!c.a()) {
            return false;
        }
        try {
            Class cls2 = f1328b;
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

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new g1());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j, byte b10) {
        f1329c.k(bArr, f1332f + j, b10);
    }

    public static void k(Object obj, long j, byte b10) {
        long j10 = (-4) & j;
        int iF = f1329c.f(j10, obj);
        int i4 = ((~((int) j)) & 3) << 3;
        m(obj, ((255 & b10) << i4) | (iF & (~(255 << i4))), j10);
    }

    public static void l(Object obj, long j, byte b10) {
        long j10 = (-4) & j;
        int i4 = (((int) j) & 3) << 3;
        m(obj, ((255 & b10) << i4) | (f1329c.f(j10, obj) & (~(255 << i4))), j10);
    }

    public static void m(Object obj, int i4, long j) {
        f1329c.n(obj, i4, j);
    }

    public static void n(Object obj, long j, long j10) {
        f1329c.o(obj, j, j10);
    }

    public static void o(Object obj, long j, Object obj2) {
        f1329c.p(obj, j, obj2);
    }
}
