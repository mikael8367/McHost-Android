package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sj extends fp1 {
    private static final sj zzB;
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    public static final int zzk = 17;
    private mp1 zzA;
    private int zzl;
    private int zzm;
    private int zzn = 1000;
    private el zzo;
    private gl zzp;
    private mp1 zzu;
    private hl zzv;
    private bk zzw;
    private vj zzx;
    private ol zzy;
    private pl zzz;

    static {
        sj sjVar = new sj();
        zzB = sjVar;
        fp1.t(sj.class, sjVar);
    }

    public sj() {
        eq1 eq1Var = eq1.f7700e;
        this.zzu = eq1Var;
        this.zzA = eq1Var;
    }

    public static sj z() {
        return zzB;
    }

    public final void A(qj qjVar) {
        this.zzm = qjVar.f12070a;
        this.zzl |= 1;
    }

    public final void B(gl glVar) {
        this.zzp = glVar;
        this.zzl |= 8;
    }

    public final gl C() {
        gl glVar = this.zzp;
        return glVar == null ? gl.z() : glVar;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzB, "\u0004\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzl", "zzm", qd.f12007q, "zzn", qd.f12015y, "zzo", "zzp", "zzu", dl.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", ik.class});
        }
        if (iD == 3) {
            return new sj();
        }
        if (iD != 4) {
            return null;
        }
        return new rj(zzB);
    }
}
