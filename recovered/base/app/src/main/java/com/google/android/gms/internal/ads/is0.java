package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class is0 extends fp1 {
    private static final is0 zzg;
    private long zza;
    private jp1 zzb = gp1.f8340e;
    private mp1 zzc;
    private mp1 zzd;
    private mp1 zze;
    private mp1 zzf;

    static {
        is0 is0Var = new is0();
        zzg = is0Var;
        fp1.t(is0.class, is0Var);
    }

    public is0() {
        eq1 eq1Var = eq1.f7700e;
        this.zzc = eq1Var;
        this.zzd = eq1Var;
        this.zze = eq1Var;
        this.zzf = eq1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzg, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0005\u0000\u0001\u0002\u0002,\u0003Ț\u0004Ț\u0005Ț\u0006Ț", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iD == 3) {
            return new is0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzg);
    }
}
