package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zs1 extends fp1 {
    private static final zs1 zzj;
    private int zza;
    private String zzb = "";
    private String zzc = "";
    private mp1 zzd;
    private mp1 zze;
    private mp1 zzf;
    private int zzg;
    private rs1 zzh;
    private String zzi;

    static {
        zs1 zs1Var = new zs1();
        zzj = zs1Var;
        fp1.t(zs1.class, zs1Var);
    }

    public zs1() {
        eq1 eq1Var = eq1.f7700e;
        this.zzd = eq1Var;
        this.zze = eq1Var;
        this.zzf = eq1Var;
        this.zzg = -1;
        this.zzi = "";
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzj, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003\u001b\u0004င\u0002\u0005ဈ\u0000\b\u001b\tဈ\u0004\nဉ\u0003", new Object[]{"zza", "zzc", "zzd", ts1.class, "zze", xs1.class, "zzg", "zzb", "zzf", ct1.class, "zzi", "zzh"});
        }
        if (iD == 3) {
            return new zs1();
        }
        if (iD != 4) {
            return null;
        }
        return new vs1(zzj);
    }
}
