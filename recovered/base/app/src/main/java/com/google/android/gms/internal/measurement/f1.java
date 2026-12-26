package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 extends l0 {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb;
    protected q2 zzc;

    public f1() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = q2.f17569f;
    }

    public static f1 e(f1 f1Var, byte[] bArr, x0 x0Var) throws r1 {
        int length = bArr.length;
        if (length != 0) {
            f1 f1VarI = f1Var.i();
            try {
                k2 k2VarA = h2.f17271c.a(f1VarI.getClass());
                k2VarA.e(f1VarI, bArr, 0, length, new ko1(x0Var));
                k2VarA.a(f1VarI);
                f1Var = f1VarI;
            } catch (o2 e10) {
                throw e10.a();
            } catch (r1 e11) {
                if (e11.f17595a) {
                    throw new r1(e11.getMessage(), e11);
                }
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof r1) {
                    throw ((r1) e12.getCause());
                }
                throw new r1(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        r(f1Var);
        return f1Var;
    }

    public static f1 n(Class cls) {
        Map map = zze;
        f1 f1Var = (f1) map.get(cls);
        if (f1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f1Var = (f1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = (f1) ((f1) v2.d(cls)).s(6);
        if (f1Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, f1Var2);
        return f1Var2;
    }

    public static void o(Class cls, f1 f1Var) {
        f1Var.h();
        zze.put(cls, f1Var);
    }

    public static Object p(Method method, f1 f1Var, Object... objArr) {
        try {
            return method.invoke(f1Var, objArr);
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

    public static final boolean q(f1 f1Var, boolean z2) {
        byte bByteValue = ((Byte) f1Var.s(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = h2.f17271c.a(f1Var.getClass()).zzl(f1Var);
        if (z2) {
            f1Var.s(2);
        }
        return zZzl;
    }

    public static void r(f1 f1Var) throws r1 {
        if (f1Var != null && !q(f1Var, true)) {
            throw new o2().a();
        }
    }

    @Override // com.google.android.gms.internal.measurement.l0
    public final int c(k2 k2Var) {
        if (g()) {
            int iC = k2Var.c(this);
            if (iC >= 0) {
                return iC;
            }
            StringBuilder sb2 = new StringBuilder(s.f0.e(iC, 42));
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iC);
            throw new IllegalStateException(sb2.toString());
        }
        int i4 = this.zzb & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iC2 = k2Var.c(this);
        if (iC2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        StringBuilder sb3 = new StringBuilder(s.f0.e(iC2, 42));
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iC2);
        throw new IllegalStateException(sb3.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return h2.f17271c.a(getClass()).d(this, (f1) obj);
    }

    public final void f(w0 w0Var) {
        k2 k2VarA = h2.f17271c.a(getClass());
        m6 m6Var = w0Var.f17744c;
        if (m6Var == null) {
            m6Var = new m6(w0Var);
        }
        k2VarA.f(this, m6Var);
    }

    public final boolean g() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            return h2.f17271c.a(getClass()).h(this);
        }
        int i4 = this.zza;
        if (i4 != 0) {
            return i4;
        }
        int iH = h2.f17271c.a(getClass()).h(this);
        this.zza = iH;
        return iH;
    }

    public final f1 i() {
        return (f1) s(4);
    }

    public final d1 j() {
        return (d1) s(5);
    }

    public final d1 k() {
        d1 d1Var = (d1) s(5);
        d1Var.g(this);
        return d1Var;
    }

    public final void l() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int m() {
        if (g()) {
            int iC = h2.f17271c.a(getClass()).c(this);
            if (iC >= 0) {
                return iC;
            }
            StringBuilder sb2 = new StringBuilder(s.f0.e(iC, 42));
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iC);
            throw new IllegalStateException(sb2.toString());
        }
        int i4 = this.zzb & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iC2 = h2.f17271c.a(getClass()).c(this);
        if (iC2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        StringBuilder sb3 = new StringBuilder(s.f0.e(iC2, 42));
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iC2);
        throw new IllegalStateException(sb3.toString());
    }

    public abstract Object s(int i4);

    public final String toString() {
        String string = super.toString();
        char[] cArr = b2.f17062a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        b2.b(this, sb2, 0);
        return sb2.toString();
    }
}
