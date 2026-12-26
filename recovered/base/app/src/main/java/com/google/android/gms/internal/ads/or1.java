package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class or1 extends fp1 {
    private static final or1 zzf;
    private int zza;
    private nr1 zzc;
    private long zzd;
    private String zzb = "";
    private String zze = "";

    static {
        or1 or1Var = new or1();
        zzf = or1Var;
        fp1.t(or1.class, or1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004ဈ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new or1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzf);
    }
}
