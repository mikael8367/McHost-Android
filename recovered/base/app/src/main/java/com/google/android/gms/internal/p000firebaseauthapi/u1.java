package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.k;
import com.google.android.gms.internal.ads.ko1;
import com.google.android.gms.internal.ads.uo1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u1 extends c1 {
    private static final Map<Class<?>, u1> zzc = new ConcurrentHashMap();
    protected r2 zzb;
    private int zzd;

    public u1() {
        this.zza = 0;
        this.zzd = -1;
        this.zzb = r2.f16763f;
    }

    public static u1 d(u1 u1Var, uo1 uo1Var, p1 p1Var) throws z1 {
        u1 u1VarP = u1Var.p();
        try {
            k2 k2Var = k2.f16567c;
            k2Var.getClass();
            l2 l2VarA = k2Var.a(u1VarP.getClass());
            k kVar = (k) uo1Var.f13654c;
            if (kVar == null) {
                kVar = new k(uo1Var, (byte) 0);
            }
            l2VarA.f(u1VarP, kVar, p1Var);
            l2VarA.a(u1VarP);
            return u1VarP;
        } catch (q2 e10) {
            throw new z1(e10.getMessage());
        } catch (z1 e11) {
            if (e11.f17009a) {
                throw new z1(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof z1) {
                throw ((z1) e12.getCause());
            }
            throw new z1(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof z1) {
                throw ((z1) e13.getCause());
            }
            throw e13;
        }
    }

    public static u1 e(u1 u1Var, f1 f1Var, p1 p1Var) throws z1 {
        j1 j1VarM = f1Var.m();
        u1 u1VarD = d(u1Var, j1VarM, p1Var);
        j1VarM.A(0);
        m(u1VarD);
        return u1VarD;
    }

    public static u1 f(u1 u1Var, byte[] bArr, p1 p1Var) throws z1 {
        int length = bArr.length;
        if (length != 0) {
            u1 u1VarP = u1Var.p();
            try {
                k2 k2Var = k2.f16567c;
                k2Var.getClass();
                l2 l2VarA = k2Var.a(u1VarP.getClass());
                ko1 ko1Var = new ko1();
                p1Var.getClass();
                l2VarA.e(u1VarP, bArr, 0, length, ko1Var);
                l2VarA.a(u1VarP);
                u1Var = u1VarP;
            } catch (q2 e10) {
                throw new z1(e10.getMessage());
            } catch (z1 e11) {
                if (e11.f17009a) {
                    throw new z1(e11.getMessage(), e11);
                }
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof z1) {
                    throw ((z1) e12.getCause());
                }
                throw new z1(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw z1.g();
            }
        }
        m(u1Var);
        return u1Var;
    }

    public static u1 g(Class cls) {
        Map<Class<?>, u1> map = zzc;
        u1 u1Var = map.get(cls);
        if (u1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                u1Var = map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (u1Var != null) {
            return u1Var;
        }
        u1 u1Var2 = (u1) ((u1) u2.a(cls)).h(6);
        if (u1Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, u1Var2);
        return u1Var2;
    }

    public static Object i(Method method, u1 u1Var, Object... objArr) {
        try {
            return method.invoke(u1Var, objArr);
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

    public static void l(Class cls, u1 u1Var) {
        u1Var.q();
        zzc.put(cls, u1Var);
    }

    public static void m(u1 u1Var) throws z1 {
        if (u1Var != null && !n(u1Var, true)) {
            throw new z1(new q2().getMessage());
        }
    }

    public static final boolean n(u1 u1Var, boolean z2) {
        byte bByteValue = ((Byte) u1Var.h(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        k2 k2Var = k2.f16567c;
        k2Var.getClass();
        boolean zC = k2Var.a(u1Var.getClass()).c(u1Var);
        if (z2) {
            u1Var.h(2);
        }
        return zC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c1
    public final int b(l2 l2Var) {
        int iD;
        int iD2;
        if (r()) {
            if (l2Var == null) {
                k2 k2Var = k2.f16567c;
                k2Var.getClass();
                iD2 = k2Var.a(getClass()).d(this);
            } else {
                iD2 = l2Var.d(this);
            }
            if (iD2 >= 0) {
                return iD2;
            }
            throw new IllegalStateException(c.e(iD2, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd;
        if ((i4 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i4 & Integer.MAX_VALUE;
        }
        if (l2Var == null) {
            k2 k2Var2 = k2.f16567c;
            k2Var2.getClass();
            iD = k2Var2.a(getClass()).d(this);
        } else {
            iD = l2Var.d(this);
        }
        j(iD);
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k2 k2Var = k2.f16567c;
        k2Var.getClass();
        return k2Var.a(getClass()).i(this, (u1) obj);
    }

    public abstract Object h(int i4);

    public final int hashCode() {
        if (r()) {
            k2 k2Var = k2.f16567c;
            k2Var.getClass();
            return k2Var.a(getClass()).b(this);
        }
        if (this.zza == 0) {
            k2 k2Var2 = k2.f16567c;
            k2Var2.getClass();
            this.zza = k2Var2.a(getClass()).b(this);
        }
        return this.zza;
    }

    public final void j(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException(c.e(i4, "serialized size must be non-negative, was "));
        }
        this.zzd = (i4 & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
    }

    public final void k(m1 m1Var) {
        k2 k2Var = k2.f16567c;
        k2Var.getClass();
        l2 l2VarA = k2Var.a(getClass());
        i7 i7Var = m1Var.f16636a;
        if (i7Var == null) {
            i7Var = new i7(m1Var);
        }
        l2VarA.g(this, i7Var);
    }

    public final s1 o() {
        return (s1) h(5);
    }

    public final u1 p() {
        return (u1) h(4);
    }

    public final void q() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean r() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = g2.f16443a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        g2.b(this, sb2, 0);
        return sb2.toString();
    }
}
