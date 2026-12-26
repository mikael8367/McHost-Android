package com.google.android.gms.internal.consent_sdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q5 extends f5 {
    private static final Map zzb = new ConcurrentHashMap();
    protected p6 zzc;
    private int zzd;

    public q5() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = p6.f16060e;
    }

    public static q5 h(Class cls) {
        Map map = zzb;
        q5 q5Var = (q5) map.get(cls);
        if (q5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                q5Var = (q5) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (q5Var != null) {
            return q5Var;
        }
        q5 q5Var2 = (q5) ((q5) v6.g(cls)).f(6);
        if (q5Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, q5Var2);
        return q5Var2;
    }

    public static Object i(Method method, q5 q5Var, Object... objArr) {
        try {
            return method.invoke(q5Var, objArr);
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

    public static void l(Class cls, q5 q5Var) {
        q5Var.k();
        zzb.put(cls, q5Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.f5
    public final void a(k5 k5Var) {
        k6 k6VarA = h6.f15962c.a(getClass());
        y5 y5Var = k5Var.f15995b;
        if (y5Var == null) {
            y5Var = new y5(k5Var);
        }
        k6VarA.d(this, y5Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.f5
    public final int b(k6 k6Var) {
        if (e()) {
            int iF = k6Var.f(this);
            if (iF >= 0) {
                return iF;
            }
            throw new IllegalStateException(l.c.e(iF, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iF2 = k6Var.f(this);
        if (iF2 < 0) {
            throw new IllegalStateException(l.c.e(iF2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iF2;
        return iF2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.f5
    public final int c() {
        if (e()) {
            int iF = h6.f15962c.a(getClass()).f(this);
            if (iF >= 0) {
                return iF;
            }
            throw new IllegalStateException(l.c.e(iF, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iF2 = h6.f15962c.a(getClass()).f(this);
        if (iF2 < 0) {
            throw new IllegalStateException(l.c.e(iF2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iF2;
        return iF2;
    }

    public final void d() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean e() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return h6.f15962c.a(getClass()).c(this, (q5) obj);
    }

    public abstract Object f(int i4);

    public final p5 g() {
        return (p5) f(5);
    }

    public final int hashCode() {
        if (e()) {
            return h6.f15962c.a(getClass()).b(this);
        }
        int i4 = this.zza;
        if (i4 != 0) {
            return i4;
        }
        int iB = h6.f15962c.a(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    public final void j() {
        h6.f15962c.a(getClass()).a(this);
        k();
    }

    public final void k() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = d6.f15917a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        d6.c(this, sb2, 0);
        return sb2.toString();
    }
}
