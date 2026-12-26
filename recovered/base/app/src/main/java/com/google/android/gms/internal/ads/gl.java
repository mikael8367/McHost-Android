package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gl extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final gl zzl;
    private int zzf;
    private String zzg = "";
    private mp1 zzh = eq1.f7700e;
    private int zzi = 1000;
    private int zzj = 1000;
    private int zzk = 1000;

    static {
        gl glVar = new gl();
        zzl = glVar;
        fp1.t(gl.class, glVar);
    }

    public static gl z() {
        return zzl;
    }

    public final void A(String str) {
        Objects.requireNonNull(str);
        this.zzf |= 1;
        this.zzg = str;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.f12015y;
            return new fq1(zzl, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzf", "zzg", "zzh", dl.class, "zzi", qdVar, "zzj", qdVar, "zzk", qdVar});
        }
        if (iD == 3) {
            return new gl();
        }
        if (iD != 4) {
            return null;
        }
        return new fl(zzl);
    }
}
