package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends fp1 {
    private static final ks0 zzc;
    private int zza;
    private long zzb;

    static {
        ks0 ks0Var = new ks0();
        zzc = ks0Var;
        fp1.t(ks0.class, ks0Var);
    }

    public static js0 z() {
        return (js0) zzc.p();
    }

    public final /* synthetic */ void A(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void B(int i4) {
        this.zza = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new ks0();
        }
        if (iD != 4) {
            return null;
        }
        return new js0(zzc);
    }
}
