package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gb1 extends fp1 {
    private static final gb1 zzd;
    private int zza;
    private long zzb;
    private int zzc;

    static {
        gb1 gb1Var = new gb1();
        zzd = gb1Var;
        fp1.t(gb1.class, gb1Var);
    }

    public static fb1 z() {
        return (fb1) zzd.p();
    }

    public final /* synthetic */ void A(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void B(int i4) {
        this.zzc = i4 - 1;
        this.zza |= 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", qd.D});
        }
        if (iD == 3) {
            return new gb1();
        }
        if (iD != 4) {
            return null;
        }
        return new fb1(zzd);
    }
}
