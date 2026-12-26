package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oq1 extends fp1 {
    private static final oq1 zzc;
    private long zza;
    private int zzb;

    static {
        oq1 oq1Var = new oq1();
        zzc = oq1Var;
        fp1.t(oq1.class, oq1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new oq1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzc);
    }
}
