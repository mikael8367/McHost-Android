package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qt0 extends fp1 {
    private static final qt0 zze;
    private int zza;
    private int zzb;
    private int zzc;
    private boolean zzd;

    static {
        qt0 qt0Var = new qt0();
        zze = qt0Var;
        fp1.t(qt0.class, qt0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\f\u0004\u0007", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new qt0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zze);
    }
}
