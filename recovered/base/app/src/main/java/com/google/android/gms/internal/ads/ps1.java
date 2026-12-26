package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ps1 extends fp1 {
    private static final ps1 zzp;
    private int zza;
    private String zzb = "";
    private String zzc = "";
    private int zzd = 4;
    private mp1 zze;
    private String zzf;
    private String zzg;
    private boolean zzh;
    private double zzi;
    private mp1 zzj;
    private int zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;

    static {
        ps1 ps1Var = new ps1();
        zzp = ps1Var;
        fp1.t(ps1.class, ps1Var);
    }

    public ps1() {
        eq1 eq1Var = eq1.f7700e;
        this.zze = eq1Var;
        this.zzf = "";
        this.zzg = "";
        this.zzj = eq1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzp, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0002\u0003\u001a\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007က\u0006\b\u001b\tဈ\u0001\n᠌\u0007\u000bဇ\b\fဇ\t\rဇ\n\u000eဇ\u000b", new Object[]{"zza", "zzb", "zzd", gr1.f8366s, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", os1.class, "zzc", "zzk", gr1.f8365r, "zzl", "zzm", "zzn", "zzo"});
        }
        if (iD == 3) {
            return new ps1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzp);
    }
}
