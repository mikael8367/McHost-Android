package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ur1 extends fp1 {
    private static final ur1 zzh;
    private int zza;
    private tr1 zzb;
    private qo1 zzd;
    private qo1 zze;
    private int zzf;
    private byte zzg = 2;
    private mp1 zzc = eq1.f7700e;

    static {
        ur1 ur1Var = new ur1();
        zzh = ur1Var;
        fp1.t(ur1.class, ur1Var);
    }

    public ur1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzd = oo1Var;
        this.zze = oo1Var;
    }

    public static sr1 z() {
        return (sr1) zzh.p();
    }

    public final void A(rr1 rr1Var) {
        mp1 mp1Var = this.zzc;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzc = mp1Var.zzh(size + size);
        }
        this.zzc.add(rr1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (iD == 1) {
            this.zzg = fp1Var == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iD == 2) {
            return new fq1(zzh, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zza", "zzb", "zzc", rr1.class, "zzd", "zze", "zzf"});
        }
        if (iD == 3) {
            return new ur1();
        }
        if (iD != 4) {
            return null;
        }
        return new sr1(zzh);
    }
}
