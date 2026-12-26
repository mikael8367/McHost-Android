package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hb extends u1 {
    private static final hb zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;

    static {
        hb hbVar = new hb();
        zzc = hbVar;
        u1.l(hb.class, hbVar);
    }

    public static hb t(f1 f1Var, p1 p1Var) {
        return (hb) u1.e(zzc, f1Var, p1Var);
    }

    public static gb w() {
        return (gb) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (fb.f16434a[i4 - 1]) {
            case 1:
                return new hb();
            case 2:
                return new gb(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzf", "zze"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (hb.class) {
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

    public final int v() {
        return this.zzf;
    }
}
