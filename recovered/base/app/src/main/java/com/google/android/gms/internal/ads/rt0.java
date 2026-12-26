package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rt0 extends fp1 {
    private static final rt0 zzf;
    private long zza;
    private long zzb;
    private mp1 zzc;
    private mp1 zzd;
    private mp1 zze;

    static {
        rt0 rt0Var = new rt0();
        zzf = rt0Var;
        fp1.t(rt0.class, rt0Var);
    }

    public rt0() {
        eq1 eq1Var = eq1.f7700e;
        this.zzc = eq1Var;
        this.zzd = eq1Var;
        this.zze = eq1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u0002\u0002\u0002\u0003Ț\u0004Ț\u0005Ț", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new rt0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzf);
    }
}
