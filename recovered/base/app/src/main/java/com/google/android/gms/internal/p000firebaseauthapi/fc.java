package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fc extends u1 {
    private static final fc zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private ic zzg;
    private f1 zzh = f1.f16410b;

    static {
        fc fcVar = new fc();
        zzc = fcVar;
        u1.l(fc.class, fcVar);
    }

    public static i2 A() {
        return (i2) zzc.h(7);
    }

    public static fc t(f1 f1Var, p1 p1Var) {
        return (fc) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void v(fc fcVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        fcVar.zzh = f1Var;
    }

    public static /* synthetic */ void w(fc fcVar, ic icVar) {
        fcVar.zzg = icVar;
        fcVar.zze |= 1;
    }

    public static ec x() {
        return (ec) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (gc.f16461a[i4 - 1]) {
            case 1:
                return new fc();
            case 2:
                return new ec(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (fc.class) {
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

    public final ic y() {
        ic icVar = this.zzg;
        return icVar == null ? ic.B() : icVar;
    }

    public final f1 z() {
        return this.zzh;
    }
}
