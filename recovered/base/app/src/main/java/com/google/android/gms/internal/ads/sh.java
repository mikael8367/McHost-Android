package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sh extends fp1 {
    private static final sh zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        sh shVar = new sh();
        zzd = shVar;
        fp1.t(sh.class, shVar);
    }

    public static sh B() {
        return zzd;
    }

    public final int A() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new sh();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }

    public final int z() {
        return this.zzb;
    }
}
