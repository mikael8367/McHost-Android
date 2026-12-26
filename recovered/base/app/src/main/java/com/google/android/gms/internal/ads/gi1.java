package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gi1 extends fp1 {
    private static final gi1 zzc;
    private int zza;
    private int zzb;

    static {
        gi1 gi1Var = new gi1();
        zzc = gi1Var;
        fp1.t(gi1.class, gi1Var);
    }

    public static gi1 B(qo1 qo1Var, yo1 yo1Var) {
        return (gi1) fp1.m(zzc, qo1Var, yo1Var);
    }

    public static fi1 C() {
        return (fi1) zzc.p();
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
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzb", "zza"});
        }
        if (iD == 3) {
            return new gi1();
        }
        if (iD != 4) {
            return null;
        }
        return new fi1(zzc);
    }

    public final int z() {
        return this.zza;
    }
}
