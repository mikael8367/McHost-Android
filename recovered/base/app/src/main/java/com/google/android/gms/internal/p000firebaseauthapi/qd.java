package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qd extends u1 {
    private static final qd zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private jd zzg;
    private f1 zzh = f1.f16410b;

    static {
        qd qdVar = new qd();
        zzc = qdVar;
        u1.l(qd.class, qdVar);
    }

    public static qd A() {
        return zzc;
    }

    public static i2 s() {
        return (i2) zzc.h(7);
    }

    public static qd u(f1 f1Var, p1 p1Var) {
        return (qd) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void w(qd qdVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        qdVar.zzh = i1Var;
    }

    public static /* synthetic */ void x(qd qdVar, jd jdVar) {
        qdVar.zzg = jdVar;
        qdVar.zze |= 1;
    }

    public static pd z() {
        return (pd) zzc.o();
    }

    public final f1 B() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (od.f16695a[i4 - 1]) {
            case 1:
                return new qd();
            case 2:
                return new pd(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (qd.class) {
                    try {
                        t1Var = zzd;
                        if (t1Var == null) {
                            t1Var = new t1();
                            zzd = t1Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return t1Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final int t() {
        return this.zzf;
    }

    public final jd y() {
        jd jdVar = this.zzg;
        return jdVar == null ? jd.z() : jdVar;
    }
}
