package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ct1 extends fp1 {
    private static final ct1 zzd;
    private int zza;
    private String zzb = "";
    private mp1 zzc = eq1.f7700e;

    static {
        ct1 ct1Var = new ct1();
        zzd = ct1Var;
        fp1.t(ct1.class, ct1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zzb", "zzc", bt1.class});
        }
        if (iD == 3) {
            return new ct1();
        }
        if (iD != 4) {
            return null;
        }
        return new vs1(zzd);
    }
}
