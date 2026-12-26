package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ss1 extends fp1 {
    private static final ss1 zze;
    private int zza;
    private String zzb = "";
    private boolean zzc;
    private boolean zzd;

    static {
        ss1 ss1Var = new ss1();
        zze = ss1Var;
        fp1.t(ss1.class, ss1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new ss1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zze);
    }
}
