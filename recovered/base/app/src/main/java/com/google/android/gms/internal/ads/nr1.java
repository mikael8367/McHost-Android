package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nr1 extends fp1 {
    private static final nr1 zzc;
    private int zza;
    private qo1 zzb = qo1.f12119b;

    static {
        nr1 nr1Var = new nr1();
        zzc = nr1Var;
        fp1.t(nr1.class, nr1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new nr1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzc);
    }
}
