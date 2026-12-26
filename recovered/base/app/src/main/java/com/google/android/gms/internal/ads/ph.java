package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ph extends fp1 {
    private static final ph zzf;
    private int zza;
    private sh zzb;
    private qo1 zzc = qo1.f12119b;
    private long zzd;
    private long zze;

    static {
        ph phVar = new ph();
        zzf = phVar;
        fp1.t(ph.class, phVar);
    }

    public static ph C() {
        return zzf;
    }

    public final qo1 A() {
        return this.zzc;
    }

    public final long B() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new ph();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzf);
    }

    public final sh z() {
        sh shVar = this.zzb;
        return shVar == null ? sh.B() : shVar;
    }
}
