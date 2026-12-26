package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ie extends fp1 {
    private static final ie zzd;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;

    static {
        ie ieVar = new ie();
        zzd = ieVar;
        fp1.t(ie.class, ieVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", qd.f12004n});
        }
        if (iD == 3) {
            return new ie();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }
}
