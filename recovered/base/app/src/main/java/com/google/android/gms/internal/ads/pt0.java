package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pt0 extends fp1 {
    private static final pt0 zzc;
    private boolean zza;
    private boolean zzb;

    static {
        pt0 pt0Var = new pt0();
        zzc = pt0Var;
        fp1.t(pt0.class, pt0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new pt0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzc);
    }
}
