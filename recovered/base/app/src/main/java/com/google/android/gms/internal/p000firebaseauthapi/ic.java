package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ic extends u1 {
    private static final ic zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private cc zzg;
    private f1 zzh;
    private f1 zzi;

    static {
        ic icVar = new ic();
        zzc = icVar;
        u1.l(ic.class, icVar);
    }

    public ic() {
        i1 i1Var = f1.f16410b;
        this.zzh = i1Var;
        this.zzi = i1Var;
    }

    public static hc A() {
        return (hc) zzc.o();
    }

    public static ic B() {
        return zzc;
    }

    public static i2 D() {
        return (i2) zzc.h(7);
    }

    public static ic u(f1 f1Var, p1 p1Var) {
        return (ic) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void w(ic icVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        icVar.zzh = f1Var;
    }

    public static /* synthetic */ void x(ic icVar, cc ccVar) {
        icVar.zzg = ccVar;
        icVar.zze |= 1;
    }

    public static /* synthetic */ void z(ic icVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        icVar.zzi = f1Var;
    }

    public final f1 C() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (jc.f16551a[i4 - 1]) {
            case 1:
                return new ic();
            case 2:
                return new hc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ic.class) {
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

    public final f1 s() {
        return this.zzi;
    }

    public final int t() {
        return this.zzf;
    }

    public final cc y() {
        cc ccVar = this.zzg;
        return ccVar == null ? cc.y() : ccVar;
    }
}
