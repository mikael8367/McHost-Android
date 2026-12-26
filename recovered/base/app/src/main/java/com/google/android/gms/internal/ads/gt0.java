package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 extends fp1 {
    private static final gt0 zzb;
    private boolean zza;

    static {
        gt0 gt0Var = new gt0();
        zzb = gt0Var;
        fp1.t(gt0.class, gt0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new gt0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzb);
    }
}
