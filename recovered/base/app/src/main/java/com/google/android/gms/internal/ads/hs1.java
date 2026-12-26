package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hs1 extends fp1 {
    private static final hs1 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        hs1 hs1Var = new hs1();
        zzd = hs1Var;
        fp1.t(hs1.class, hs1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            gr1 gr1Var = gr1.f8362o;
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", gr1Var, "zzc", gr1Var});
        }
        if (iD == 3) {
            return new hs1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzd);
    }
}
