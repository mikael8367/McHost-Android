package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class fp1 extends ho1 {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static final ConcurrentMap<Class<?>, Object> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc;
    protected qq1 zzt;

    public fp1() {
        this.zzq = 0;
        this.zzc = -1;
        this.zzt = qq1.f12148f;
    }

    public static Object j(Method method, fp1 fp1Var, Object... objArr) {
        try {
            return method.invoke(fp1Var, objArr);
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

    public static vp1 k(lp1 lp1Var) {
        vp1 vp1Var = (vp1) lp1Var;
        int i4 = vp1Var.f13969c;
        return vp1Var.zzh(i4 + i4);
    }

    public static fp1 l(fp1 fp1Var, uo1 uo1Var, yo1 yo1Var) throws qp1 {
        fp1 fp1VarO = fp1Var.o();
        try {
            jq1 jq1VarA = dq1.f7363b.a(fp1VarO.getClass());
            androidx.datastore.preferences.protobuf.k kVar = (androidx.datastore.preferences.protobuf.k) uo1Var.f13654c;
            if (kVar == null) {
                kVar = new androidx.datastore.preferences.protobuf.k(uo1Var);
            }
            jq1VarA.c(fp1VarO, kVar, yo1Var);
            jq1VarA.a(fp1VarO);
            return fp1VarO;
        } catch (pq1 e10) {
            throw new qp1(e10.getMessage());
        } catch (qp1 e11) {
            if (e11.f12124a) {
                throw new qp1(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof qp1) {
                throw ((qp1) e12.getCause());
            }
            throw new qp1(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof qp1) {
                throw ((qp1) e13.getCause());
            }
            throw e13;
        }
    }

    public static fp1 m(fp1 fp1Var, qo1 qo1Var, yo1 yo1Var) throws qp1 {
        uo1 uo1VarP = qo1Var.p();
        fp1 fp1VarL = l(fp1Var, uo1VarP, yo1Var);
        uo1VarP.y(0);
        y(fp1VarL);
        return fp1VarL;
    }

    public static fp1 n(fp1 fp1Var, byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = x(fp1Var, bArr, bArr.length, yo1Var);
        y(fp1VarX);
        return fp1VarX;
    }

    public static bq1 r(Class cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            s(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            throw new IllegalStateException("Default instance cannot be null.");
        }
        if (obj instanceof bq1) {
            return (bq1) obj;
        }
        dp1 dp1Var = new dp1((fp1) obj);
        return concurrentMap.replace((Class<?>) cls, obj, dp1Var) ? dp1Var : (bq1) concurrentMap.get(cls);
    }

    public static fp1 s(Class cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (obj == null) {
            obj = ((cp1) ((fp1) uq1.a(cls)).v(5, null)).f6963a;
            if (obj == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, obj);
        }
        return obj instanceof fp1 ? (fp1) obj : ((dp1) obj).f7357a;
    }

    public static void t(Class cls, fp1 fp1Var) {
        fp1Var.i();
        zzd.put(cls, fp1Var);
    }

    public static final boolean w(fp1 fp1Var, boolean z2) {
        Object objV = fp1Var.v(1, null);
        if (objV != null) {
            if (objV instanceof Byte) {
                byte bByteValue = ((Byte) objV).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zZzl = dq1.f7363b.a(fp1Var.getClass()).zzl(fp1Var);
            if (z2) {
                fp1Var.v(2, true == zZzl ? fp1Var : null);
            }
            return zZzl;
        }
        return true;
    }

    public static fp1 x(fp1 fp1Var, byte[] bArr, int i4, yo1 yo1Var) throws qp1 {
        if (i4 == 0) {
            return fp1Var;
        }
        fp1 fp1VarO = fp1Var.o();
        try {
            jq1 jq1VarA = dq1.f7363b.a(fp1VarO.getClass());
            jq1VarA.d(fp1VarO, bArr, 0, i4, new ko1(yo1Var));
            jq1VarA.a(fp1VarO);
            return fp1VarO;
        } catch (pq1 e10) {
            throw new qp1(e10.getMessage());
        } catch (qp1 e11) {
            if (e11.f12124a) {
                throw new qp1(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof qp1) {
                throw ((qp1) e12.getCause());
            }
            throw new qp1(e12.getMessage(), e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static void y(fp1 fp1Var) throws qp1 {
        if (fp1Var != null && !w(fp1Var, true)) {
            throw new qp1(new pq1().getMessage());
        }
    }

    @Override // com.google.android.gms.internal.ads.ho1
    public final int d(jq1 jq1Var) {
        int iF;
        int iF2;
        if (h()) {
            if (jq1Var == null) {
                iF2 = dq1.f7363b.a(getClass()).f(this);
            } else {
                iF2 = jq1Var.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            throw new IllegalStateException(s.f0.m(iF2, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(iF2).length() + 42)));
        }
        int i4 = this.zzc;
        if ((i4 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i4 & Integer.MAX_VALUE;
        }
        if (jq1Var == null) {
            iF = dq1.f7363b.a(getClass()).f(this);
        } else {
            iF = jq1Var.f(this);
        }
        g(iF);
        return iF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return dq1.f7363b.a(getClass()).g(this, (fp1) obj);
    }

    public final void g(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException(s.f0.m(i4, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i4).length() + 42)));
        }
        this.zzc = i4 | (this.zzc & zza);
    }

    public final boolean h() {
        return this.zzc < 0;
    }

    public final int hashCode() {
        if (h()) {
            return dq1.f7363b.a(getClass()).h(this);
        }
        if (this.zzq == 0) {
            this.zzq = dq1.f7363b.a(getClass()).h(this);
        }
        return this.zzq;
    }

    public final void i() {
        this.zzc &= Integer.MAX_VALUE;
    }

    public final fp1 o() {
        return (fp1) v(4, null);
    }

    public final cp1 p() {
        return (cp1) v(5, null);
    }

    public final cp1 q() {
        cp1 cp1Var = (cp1) v(5, null);
        cp1Var.f(this);
        return cp1Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = yp1.f15356a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        yp1.b(this, sb2, 0);
        return sb2.toString();
    }

    public final void u(xo1 xo1Var) {
        jq1 jq1VarA = dq1.f7363b.a(getClass());
        fl0 fl0Var = (fl0) xo1Var.f14613a;
        if (fl0Var == null) {
            fl0Var = new fl0(xo1Var);
        }
        jq1VarA.e(this, fl0Var);
    }

    public abstract Object v(int i4, fp1 fp1Var);
}
