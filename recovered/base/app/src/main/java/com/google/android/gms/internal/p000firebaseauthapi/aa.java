package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aa extends u1 {
    private static final aa zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private ga zzg;
    private sc zzh;

    static {
        aa aaVar = new aa();
        zzc = aaVar;
        u1.l(aa.class, aaVar);
    }

    public static aa t(f1 f1Var, p1 p1Var) {
        return (aa) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(aa aaVar, ga gaVar) {
        aaVar.zzg = gaVar;
        aaVar.zze |= 1;
    }

    public static /* synthetic */ void v(aa aaVar, sc scVar) {
        aaVar.zzh = scVar;
        aaVar.zze |= 2;
    }

    public static z9 w() {
        return (z9) zzc.o();
    }

    public static i2 z() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (y9.f16989a[i4 - 1]) {
            case 1:
                return new aa();
            case 2:
                return new z9(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (aa.class) {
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

    public final ga x() {
        ga gaVar = this.zzg;
        return gaVar == null ? ga.w() : gaVar;
    }

    public final sc y() {
        sc scVar = this.zzh;
        return scVar == null ? sc.y() : scVar;
    }
}
