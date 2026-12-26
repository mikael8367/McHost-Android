package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ek extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final ek zzh;
    private int zzd;
    private String zze = "";
    private int zzf;
    private fk zzg;

    static {
        ek ekVar = new ek();
        zzh = ekVar;
        fp1.t(ek.class, ekVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", qd.f12015y, "zzg"});
        }
        if (iD == 3) {
            return new ek();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzh);
    }
}
