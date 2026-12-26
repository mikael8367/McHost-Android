package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ol extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final ol zzf;
    private int zzc;
    private int zzd;
    private jp1 zze = gp1.f8340e;

    static {
        ol olVar = new ol();
        zzf = olVar;
        fp1.t(ol.class, olVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u0016", new Object[]{"zzc", "zzd", qd.f12015y, "zze"});
        }
        if (iD == 3) {
            return new ol();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzf);
    }
}
