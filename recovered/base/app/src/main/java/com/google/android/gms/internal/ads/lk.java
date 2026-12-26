package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final lk zzj;
    private int zze;
    private hk zzf;
    private int zzg = 1000;
    private kk zzh;
    private fk zzi;

    static {
        lk lkVar = new lk();
        zzj = lkVar;
        fp1.t(lk.class, lkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzj, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", qd.f12015y, "zzh", "zzi"});
        }
        if (iD == 3) {
            return new lk();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzj);
    }
}
