package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kk extends fp1 {
    public static final int zza = 1;
    private static final kk zzd;
    private int zzb;
    private int zzc;

    static {
        kk kkVar = new kk();
        zzd = kkVar;
        fp1.t(kk.class, kkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzc", qd.f12011u});
        }
        if (iD == 3) {
            return new kk();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }
}
