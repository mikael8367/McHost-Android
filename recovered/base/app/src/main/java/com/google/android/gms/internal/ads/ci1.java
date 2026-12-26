package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 extends fp1 {
    private static final ci1 zzc;
    private int zza;
    private int zzb;

    static {
        ci1 ci1Var = new ci1();
        zzc = ci1Var;
        fp1.t(ci1.class, ci1Var);
    }

    public static ci1 B(qo1 qo1Var, yo1 yo1Var) {
        return (ci1) fp1.m(zzc, qo1Var, yo1Var);
    }

    public static bi1 C() {
        return (bi1) zzc.p();
    }

    public final int A() {
        return this.zzb;
    }

    public final /* synthetic */ void D(int i4) {
        this.zza = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new ci1();
        }
        if (iD != 4) {
            return null;
        }
        return new bi1(zzc);
    }

    public final int z() {
        return this.zza;
    }
}
