package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ys1 extends fp1 {
    private static final ys1 zzl;
    private int zza;
    private qo1 zzb = qo1.f12119b;
    private jp1 zzc;
    private long zzd;
    private jp1 zze;
    private mp1 zzf;
    private String zzg;
    private mp1 zzh;
    private zs1 zzi;
    private at1 zzj;
    private qn1 zzk;

    static {
        ys1 ys1Var = new ys1();
        zzl = ys1Var;
        fp1.t(ys1.class, ys1Var);
    }

    public ys1() {
        gp1 gp1Var = gp1.f8340e;
        this.zzc = gp1Var;
        this.zze = gp1Var;
        eq1 eq1Var = eq1.f7700e;
        this.zzf = eq1Var;
        this.zzg = "";
        this.zzh = eq1Var;
    }

    public static ys1 z(byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = fp1.x(zzl, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (ys1) fp1VarX;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzl, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"zza", "zzc", "zzd", "zze", "zzh", ts1.class, "zzi", "zzg", "zzj", "zzf", "zzb", "zzk"});
        }
        if (iD == 3) {
            return new ys1();
        }
        if (iD != 4) {
            return null;
        }
        return new vs1(zzl);
    }
}
