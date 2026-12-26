package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gs1 extends fp1 {
    private static final gs1 zzf;
    private int zza;
    private String zzb = "";
    private mp1 zzc;
    private mp1 zzd;
    private String zze;

    static {
        gs1 gs1Var = new gs1();
        zzf = gs1Var;
        fp1.t(gs1.class, gs1Var);
    }

    public gs1() {
        eq1 eq1Var = eq1.f7700e;
        this.zzc = eq1Var;
        this.zzd = eq1Var;
        this.zze = "";
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new gs1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzf);
    }
}
