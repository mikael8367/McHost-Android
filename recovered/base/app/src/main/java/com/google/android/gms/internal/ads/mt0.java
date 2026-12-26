package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 extends fp1 {
    private static final mt0 zze;
    private int zza;
    private int zzc;
    private String zzb = "";
    private String zzd = "";

    static {
        mt0 mt0Var = new mt0();
        zze = mt0Var;
        fp1.t(mt0.class, mt0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new mt0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zze);
    }
}
