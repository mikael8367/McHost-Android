package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pa extends u1 {
    private static final pa zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private va zzg;
    private f1 zzh = f1.f16410b;

    static {
        pa paVar = new pa();
        zzc = paVar;
        u1.l(pa.class, paVar);
    }

    public static pa t(f1 f1Var, p1 p1Var) {
        return (pa) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(pa paVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        paVar.zzh = i1Var;
    }

    public static /* synthetic */ void v(pa paVar, va vaVar) {
        paVar.zzg = vaVar;
        paVar.zze |= 1;
    }

    public static oa w() {
        return (oa) zzc.o();
    }

    public static i2 z() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (na.f16669a[i4 - 1]) {
            case 1:
                return new pa();
            case 2:
                return new oa(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (pa.class) {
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

    public final int s() {
        return this.zzf;
    }

    public final va x() {
        va vaVar = this.zzg;
        return vaVar == null ? va.v() : vaVar;
    }

    public final f1 y() {
        return this.zzh;
    }
}
