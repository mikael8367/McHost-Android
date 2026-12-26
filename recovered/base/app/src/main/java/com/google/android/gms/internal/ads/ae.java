package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ae extends fp1 {
    private static final ae zzc;
    private int zza;
    private int zzb;

    static {
        ae aeVar = new ae();
        zzc = aeVar;
        fp1.t(ae.class, aeVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", qd.f12000i});
        }
        if (iD == 3) {
            return new ae();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzc);
    }
}
