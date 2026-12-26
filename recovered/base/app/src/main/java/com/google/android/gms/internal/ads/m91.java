package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m91 extends s80 {
    public static final Unsafe L;
    public static final long M;
    public static final long N;
    public static final long O;
    public static final long P;
    public static final long Q;

    static {
        Unsafe unsafeR0;
        try {
            try {
                unsafeR0 = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeR0 = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, p91.f11574a);
                } catch (Exception unused2) {
                    unsafeR0 = r0();
                    Unsafe unsafe = unsafeR0;
                }
            }
            try {
                N = unsafeR0.objectFieldOffset(o91.class.getDeclaredField("c"));
                M = unsafeR0.objectFieldOffset(o91.class.getDeclaredField("b"));
                O = unsafeR0.objectFieldOffset(o91.class.getDeclaredField("a"));
                P = unsafeR0.objectFieldOffset(n91.class.getDeclaredField("a"));
                Q = unsafeR0.objectFieldOffset(n91.class.getDeclaredField("b"));
                L = unsafeR0;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    public static /* synthetic */ Unsafe r0() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean J(o91 o91Var, n91 n91Var, n91 n91Var2) {
        return k91.a(L, o91Var, N, n91Var, n91Var2);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean P(g91 g91Var, d91 d91Var, d91 d91Var2) {
        return j91.a(L, g91Var, M, d91Var, d91Var2);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final n91 R(g91 g91Var) {
        n91 n91Var;
        n91 n91Var2 = n91.f10817c;
        do {
            n91Var = g91Var.f11252c;
            if (n91Var2 == n91Var) {
                break;
            }
        } while (!J(g91Var, n91Var, n91Var2));
        return n91Var;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final d91 W(g91 g91Var) {
        d91 d91Var;
        d91 d91Var2 = d91.f7206d;
        do {
            d91Var = g91Var.f11251b;
            if (d91Var2 == d91Var) {
                break;
            }
        } while (!P(g91Var, d91Var, d91Var2));
        return d91Var;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean b0(o91 o91Var, Object obj, Object obj2) {
        return l91.a(L, o91Var, O, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void o(n91 n91Var, Thread thread) {
        L.putObject(n91Var, P, thread);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void y(n91 n91Var, n91 n91Var2) {
        L.putObject(n91Var, Q, n91Var2);
    }
}
