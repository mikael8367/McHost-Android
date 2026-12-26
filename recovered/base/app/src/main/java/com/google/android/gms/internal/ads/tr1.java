package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tr1 extends fp1 {
    private static final tr1 zze;
    private int zza;
    private qo1 zzb;
    private qo1 zzc;
    private qo1 zzd;

    static {
        tr1 tr1Var = new tr1();
        zze = tr1Var;
        fp1.t(tr1.class, tr1Var);
    }

    public tr1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzb = oo1Var;
        this.zzc = oo1Var;
        this.zzd = oo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new tr1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zze);
    }
}
