package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class at1 extends fp1 {
    private static final at1 zzf;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private mp1 zze = eq1.f7700e;

    static {
        at1 at1Var = new at1();
        zzf = at1Var;
        fp1.t(at1.class, at1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new at1();
        }
        if (iD != 4) {
            return null;
        }
        return new vs1(zzf);
    }
}
