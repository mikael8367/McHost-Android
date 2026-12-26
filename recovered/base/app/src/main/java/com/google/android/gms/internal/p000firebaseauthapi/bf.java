package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bf extends u1 {
    private static final bf zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private ef zzg;

    static {
        bf bfVar = new bf();
        zzc = bfVar;
        u1.l(bf.class, bfVar);
    }

    public static bf t(f1 f1Var, p1 p1Var) {
        return (bf) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(bf bfVar, ef efVar) {
        bfVar.zzg = efVar;
        bfVar.zze |= 1;
    }

    public static af v() {
        return (af) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (cf.f16299a[i4 - 1]) {
            case 1:
                return new bf();
            case 2:
                return new af(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (bf.class) {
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

    public final ef w() {
        ef efVar = this.zzg;
        return efVar == null ? ef.v() : efVar;
    }
}
