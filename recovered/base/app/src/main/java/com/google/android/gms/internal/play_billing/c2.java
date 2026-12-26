package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.ko1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 extends o1 {
    private static final Map zzb = new ConcurrentHashMap();
    protected k3 zzc;
    private int zzd;

    public c2() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = k3.f18020f;
    }

    public static void f(Class cls, c2 c2Var) {
        c2Var.e();
        zzb.put(cls, c2Var);
    }

    public static final boolean i(c2 c2Var, boolean z2) {
        byte bByteValue = ((Byte) c2Var.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zA = z2.f18164c.a(c2Var.getClass()).a(c2Var);
        if (z2) {
            c2Var.j(2);
        }
        return zA;
    }

    public static c2 m(Class cls) {
        Map map = zzb;
        c2 c2Var = (c2) map.get(cls);
        if (c2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                c2Var = (c2) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (c2Var != null) {
            return c2Var;
        }
        c2 c2Var2 = (c2) ((c2) p3.g(cls)).j(6);
        if (c2Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, c2Var2);
        return c2Var2;
    }

    public static c2 n(c2 c2Var, byte[] bArr) throws l2 {
        int length = bArr.length;
        w1 w1Var = w1.f18132a;
        int i4 = q1.f18081a;
        w1 w1Var2 = w1.f18132a;
        if (length != 0) {
            c2 c2Var2 = (c2) c2Var.j(4);
            try {
                c3 c3VarA = z2.f18164c.a(c2Var2.getClass());
                ko1 ko1Var = new ko1();
                w1Var2.getClass();
                c3VarA.b(c2Var2, bArr, 0, length, ko1Var);
                c3VarA.zzf(c2Var2);
                c2Var = c2Var2;
            } catch (j3 e10) {
                throw new l2(e10.getMessage());
            } catch (l2 e11) {
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof l2) {
                    throw ((l2) e12.getCause());
                }
                throw new l2(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new l2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (c2Var == null || i(c2Var, true)) {
            return c2Var;
        }
        throw new l2(new j3().getMessage());
    }

    public static Object o(Method method, c2 c2Var, Object... objArr) {
        try {
            return method.invoke(c2Var, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.o1
    public final void a(u1 u1Var) {
        c3 c3VarA = z2.f18164c.a(getClass());
        p2 p2Var = u1Var.f18105g;
        if (p2Var == null) {
            p2Var = new p2(u1Var);
        }
        c3VarA.d(this, p2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.o1
    public final int c(c3 c3Var) {
        if (h()) {
            int iC = c3Var.c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException(l.c.e(iC, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iC2 = c3Var.c(this);
        if (iC2 < 0) {
            throw new IllegalStateException(l.c.e(iC2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
        return iC2;
    }

    @Override // com.google.android.gms.internal.play_billing.o1
    public final int d() {
        if (h()) {
            int iC = z2.f18164c.a(getClass()).c(this);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException(l.c.e(iC, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iC2 = z2.f18164c.a(getClass()).c(this);
        if (iC2 < 0) {
            throw new IllegalStateException(l.c.e(iC2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
        return iC2;
    }

    public final void e() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return z2.f18164c.a(getClass()).f(this, (c2) obj);
    }

    public final void g() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean h() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (h()) {
            return z2.f18164c.a(getClass()).e(this);
        }
        int i4 = this.zza;
        if (i4 != 0) {
            return i4;
        }
        int iE = z2.f18164c.a(getClass()).e(this);
        this.zza = iE;
        return iE;
    }

    public abstract Object j(int i4);

    public final b2 k() {
        return (b2) j(5);
    }

    public final b2 l() {
        b2 b2Var = (b2) j(5);
        if (!b2Var.f17893a.equals(this)) {
            if (!b2Var.f17894b.h()) {
                b2Var.e();
            }
            c2 c2Var = b2Var.f17894b;
            z2.f18164c.a(c2Var.getClass()).zzg(c2Var, this);
        }
        return b2Var;
    }

    public final void p() {
        z2.f18164c.a(getClass()).zzf(this);
        e();
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = v2.f18122a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        v2.c(this, sb2, 0);
        return sb2.toString();
    }
}
