package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vr1 extends fp1 {
    private static final vr1 zze;
    private int zza;
    private int zzb;
    private qo1 zzc;
    private qo1 zzd;

    static {
        vr1 vr1Var = new vr1();
        zze = vr1Var;
        fp1.t(vr1.class, vr1Var);
    }

    public vr1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzc = oo1Var;
        this.zzd = oo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new vr1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zze);
    }
}
