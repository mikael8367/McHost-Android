package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class br1 extends fp1 {
    private static final br1 zzc;
    private jp1 zza;
    private jp1 zzb;

    static {
        br1 br1Var = new br1();
        zzc = br1Var;
        fp1.t(br1.class, br1Var);
    }

    public br1() {
        gp1 gp1Var = gp1.f8340e;
        this.zza = gp1Var;
        this.zzb = gp1Var;
    }

    public static br1 z(byte[] bArr, yo1 yo1Var) {
        return (br1) fp1.n(zzc, bArr, yo1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new br1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzc);
    }
}
