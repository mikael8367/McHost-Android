package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tj1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final tj1 zze;
    private int zzb;
    private int zzc;
    private vj1 zzd;

    static {
        tj1 tj1Var = new tj1();
        zze = tj1Var;
        fp1.t(tj1.class, tj1Var);
    }

    public static tj1 B(qo1 qo1Var, yo1 yo1Var) {
        return (tj1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static sj1 C() {
        return (sj1) zze.p();
    }

    public final vj1 A() {
        vj1 vj1Var = this.zzd;
        return vj1Var == null ? vj1.C() : vj1Var;
    }

    public final /* synthetic */ void D(vj1 vj1Var) {
        this.zzd = vj1Var;
        this.zzb |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new tj1();
        }
        if (iD != 4) {
            return null;
        }
        return new sj1(zze);
    }

    public final int z() {
        return this.zzc;
    }
}
