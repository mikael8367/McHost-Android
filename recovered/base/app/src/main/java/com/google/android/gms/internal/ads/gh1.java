package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gh1 extends fp1 {
    private static final gh1 zzd;
    private int zza;
    private int zzb;
    private ih1 zzc;

    static {
        gh1 gh1Var = new gh1();
        zzd = gh1Var;
        fp1.t(gh1.class, gh1Var);
    }

    public static gh1 B(qo1 qo1Var, yo1 yo1Var) {
        return (gh1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static fh1 C() {
        return (fh1) zzd.p();
    }

    public final ih1 A() {
        ih1 ih1Var = this.zzc;
        return ih1Var == null ? ih1.B() : ih1Var;
    }

    public final /* synthetic */ void D(int i4) {
        this.zzb = i4;
    }

    public final /* synthetic */ void E(ih1 ih1Var) {
        this.zzc = ih1Var;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new gh1();
        }
        if (iD != 4) {
            return null;
        }
        return new fh1(zzd);
    }

    public final int z() {
        return this.zzb;
    }
}
