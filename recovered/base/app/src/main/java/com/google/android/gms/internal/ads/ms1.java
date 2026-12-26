package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ms1 extends fp1 {
    private static final ms1 zzd;
    private int zza;
    private String zzb = "";
    private String zzc = "";

    static {
        ms1 ms1Var = new ms1();
        zzd = ms1Var;
        fp1.t(ms1.class, ms1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ms1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzd);
    }
}
