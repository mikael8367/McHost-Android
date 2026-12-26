package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pe extends fp1 {
    private static final pe zzc;
    private lp1 zza;
    private lp1 zzb;

    static {
        pe peVar = new pe();
        zzc = peVar;
        fp1.t(pe.class, peVar);
    }

    public pe() {
        vp1 vp1Var = vp1.f13967e;
        this.zza = vp1Var;
        this.zzb = vp1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001%\u0002%", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new pe();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzc);
    }
}
