package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uj extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final uj zzf;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        uj ujVar = new uj();
        zzf = ujVar;
        fp1.t(uj.class, ujVar);
    }

    public static tj z() {
        return (tj) zzf.p();
    }

    public final void A(int i4) {
        this.zzd = t.f.d(i4);
        this.zzc |= 1;
    }

    public final void B(int i4) {
        int i10 = 1;
        if (i4 == 1) {
            i10 = 0;
        } else if (i4 != 2) {
            if (i4 != 3) {
                i10 = 4;
                if (i4 != 4) {
                    throw null;
                }
            } else {
                i10 = 2;
            }
        }
        this.zze = i10;
        this.zzc |= 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzc", "zzd", qd.f12009s, "zze", qd.f12008r});
        }
        if (iD == 3) {
            return new uj();
        }
        if (iD != 4) {
            return null;
        }
        return new tj(zzf);
    }
}
