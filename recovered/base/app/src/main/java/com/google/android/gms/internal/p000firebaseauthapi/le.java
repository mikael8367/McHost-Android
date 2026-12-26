package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class le extends u1 {
    private static final le zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private oe zzg;

    static {
        le leVar = new le();
        zzc = leVar;
        u1.l(le.class, leVar);
    }

    public static le t(f1 f1Var, p1 p1Var) {
        return (le) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(le leVar, oe oeVar) {
        leVar.zzg = oeVar;
        leVar.zze |= 1;
    }

    public static ke v() {
        return (ke) zzc.o();
    }

    public static i2 x() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (je.f16552a[i4 - 1]) {
            case 1:
                return new le();
            case 2:
                return new ke(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (le.class) {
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

    public final oe w() {
        oe oeVar = this.zzg;
        return oeVar == null ? oe.v() : oeVar;
    }
}
