package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ar1 extends fp1 {
    private static final ar1 zzd;
    private int zza;
    private String zzb = "";
    private jp1 zzc = gp1.f8340e;

    static {
        ar1 ar1Var = new ar1();
        zzd = ar1Var;
        fp1.t(ar1.class, ar1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ar1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzd);
    }
}
