package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kf extends u1 {
    private static final kf zzc;
    private static volatile i2 zzd;
    private int zze;

    static {
        kf kfVar = new kf();
        zzc = kfVar;
        u1.l(kf.class, kfVar);
    }

    public static kf t(f1 f1Var, p1 p1Var) {
        return (kf) u1.e(zzc, f1Var, p1Var);
    }

    public static kf u() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (lf.f16620a[i4 - 1]) {
            case 1:
                return new kf();
            case 2:
                return new sb(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (kf.class) {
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
        return this.zze;
    }
}
