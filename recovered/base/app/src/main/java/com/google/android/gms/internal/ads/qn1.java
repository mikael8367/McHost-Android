package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qn1 extends fp1 {
    private static final qn1 zzf;
    private int zza;
    private qo1 zzb = qo1.f12119b;
    private String zzc = "";
    private mp1 zzd = eq1.f7700e;
    private boolean zze;

    static {
        qn1 qn1Var = new qn1();
        zzf = qn1Var;
        fp1.t(qn1.class, qn1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzd", "zze", "zzc"});
        }
        if (iD == 3) {
            return new qn1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzf);
    }
}
