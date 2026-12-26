package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ge extends fp1 {
    private static final ge zzd;
    private int zza;
    private int zzb;
    private long zzc = -1;

    static {
        ge geVar = new ge();
        zzd = geVar;
        fp1.t(ge.class, geVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zza", "zzb", qd.f11998g, "zzc"});
        }
        if (iD == 3) {
            return new ge();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }
}
