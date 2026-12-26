package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final zk zzf;
    private int zzc;
    private int zzd = 1000;
    private kk zze;

    static {
        zk zkVar = new zk();
        zzf = zkVar;
        fp1.t(zk.class, zkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", qd.f12015y, "zze"});
        }
        if (iD == 3) {
            return new zk();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzf);
    }
}
