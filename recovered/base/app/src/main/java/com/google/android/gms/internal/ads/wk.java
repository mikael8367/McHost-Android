package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final wk zzh;
    private int zzd;
    private int zze = 1000;
    private kk zzf;
    private fk zzg;

    static {
        wk wkVar = new wk();
        zzh = wkVar;
        fp1.t(wk.class, wkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", qd.f12015y, "zzf", "zzg"});
        }
        if (iD == 3) {
            return new wk();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzh);
    }
}
