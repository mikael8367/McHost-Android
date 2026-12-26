package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wr1 extends fp1 {
    private static final wr1 zzi;
    private int zza;
    private vr1 zzb;
    private qo1 zzd;
    private qo1 zze;
    private int zzf;
    private qo1 zzg;
    private byte zzh = 2;
    private mp1 zzc = eq1.f7700e;

    static {
        wr1 wr1Var = new wr1();
        zzi = wr1Var;
        fp1.t(wr1.class, wr1Var);
    }

    public wr1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzd = oo1Var;
        this.zze = oo1Var;
        this.zzg = oo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (iD == 1) {
            this.zzh = fp1Var == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iD == 2) {
            return new fq1(zzi, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zza", "zzb", "zzc", rr1.class, "zzd", "zze", "zzf", "zzg"});
        }
        if (iD == 3) {
            return new wr1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzi);
    }
}
