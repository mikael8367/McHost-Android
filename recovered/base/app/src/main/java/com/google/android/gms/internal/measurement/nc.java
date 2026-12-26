package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nc extends f1 {
    private static final nc zzg;
    private static volatile f2 zzh;
    private int zzb;
    private String zze = "";
    private long zzf;

    static {
        nc ncVar = new nc();
        zzg = ncVar;
        f1.o(nc.class, ncVar);
    }

    public static nc v() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new nc();
        }
        if (i10 == 4) {
            return new f8(zzg);
        }
        if (i10 == 5) {
            return zzg;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzh;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (nc.class) {
            try {
                e1Var = zzh;
                if (e1Var == null) {
                    e1Var = new e1(zzg);
                    zzh = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final String t() {
        return this.zze;
    }

    public final long u() {
        return this.zzf;
    }
}
