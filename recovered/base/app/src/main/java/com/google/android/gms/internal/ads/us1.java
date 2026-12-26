package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class us1 extends fp1 {
    private static final us1 zzd;
    private int zza;
    private String zzb = "";
    private int zzc;

    static {
        us1 us1Var = new us1();
        zzd = us1Var;
        fp1.t(us1.class, us1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", gr1.f8370w});
        }
        if (iD == 3) {
            return new us1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzd);
    }
}
