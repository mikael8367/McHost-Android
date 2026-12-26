package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ga extends u1 {
    private static final ga zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private ma zzg;
    private f1 zzh = f1.f16410b;

    static {
        ga gaVar = new ga();
        zzc = gaVar;
        u1.l(ga.class, gaVar);
    }

    public static /* synthetic */ void t(ga gaVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        gaVar.zzh = i1Var;
    }

    public static /* synthetic */ void u(ga gaVar, ma maVar) {
        gaVar.zzg = maVar;
        gaVar.zze |= 1;
    }

    public static fa v() {
        return (fa) zzc.o();
    }

    public static ga w() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ea.f16402a[i4 - 1]) {
            case 1:
                return new ga();
            case 2:
                return new fa(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ga.class) {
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

    public final ma x() {
        ma maVar = this.zzg;
        return maVar == null ? ma.v() : maVar;
    }

    public final f1 y() {
        return this.zzh;
    }
}
