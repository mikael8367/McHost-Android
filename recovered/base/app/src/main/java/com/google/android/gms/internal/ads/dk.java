package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final dk zzf;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        dk dkVar = new dk();
        zzf = dkVar;
        fp1.t(dk.class, dkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new dk();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzf);
    }
}
