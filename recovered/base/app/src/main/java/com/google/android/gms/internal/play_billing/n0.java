package com.google.android.gms.internal.play_billing;

import cf.hj;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends hj {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Unsafe f18042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f18043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f18044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f18045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f18046i;
    public static final long j;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new s0());
        }
        try {
            f18044g = unsafe.objectFieldOffset(p0.class.getDeclaredField("c"));
            f18043f = unsafe.objectFieldOffset(p0.class.getDeclaredField("b"));
            f18045h = unsafe.objectFieldOffset(p0.class.getDeclaredField("a"));
            f18046i = unsafe.objectFieldOffset(o0.class.getDeclaredField("a"));
            j = unsafe.objectFieldOffset(o0.class.getDeclaredField("b"));
            f18042e = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // cf.hj
    public final void A(o0 o0Var, o0 o0Var2) {
        f18042e.putObject(o0Var, j, o0Var2);
    }

    @Override // cf.hj
    public final void B(o0 o0Var, Thread thread) {
        f18042e.putObject(o0Var, f18046i, thread);
    }

    @Override // cf.hj
    public final boolean C(y0 y0Var, j0 j0Var, j0 j0Var2) {
        return r0.a(f18042e, y0Var, f18043f, j0Var, j0Var2);
    }

    @Override // cf.hj
    public final boolean D(p0 p0Var, Object obj, Object obj2) {
        return r0.a(f18042e, p0Var, f18045h, obj, obj2);
    }

    @Override // cf.hj
    public final boolean E(p0 p0Var, o0 o0Var, o0 o0Var2) {
        return r0.a(f18042e, p0Var, f18044g, o0Var, o0Var2);
    }

    @Override // cf.hj
    public final j0 x(y0 y0Var) {
        j0 j0Var;
        j0 j0Var2 = j0.f18010d;
        do {
            j0Var = y0Var.f18068b;
            if (j0Var2 == j0Var) {
                break;
            }
        } while (!C(y0Var, j0Var, j0Var2));
        return j0Var;
    }

    @Override // cf.hj
    public final o0 z(y0 y0Var) {
        o0 o0Var;
        o0 o0Var2 = o0.f18058c;
        do {
            o0Var = y0Var.f18069c;
            if (o0Var2 == o0Var) {
                break;
            }
        } while (!E(y0Var, o0Var, o0Var2));
        return o0Var;
    }
}
