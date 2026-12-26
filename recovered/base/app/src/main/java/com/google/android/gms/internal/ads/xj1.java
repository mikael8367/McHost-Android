package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xj1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final xj1 zze;
    private int zzb;
    private int zzc;
    private ak1 zzd;

    static {
        xj1 xj1Var = new xj1();
        zze = xj1Var;
        fp1.t(xj1.class, xj1Var);
    }

    public static xj1 B(qo1 qo1Var, yo1 yo1Var) {
        return (xj1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static wj1 C() {
        return (wj1) zze.p();
    }

    public final ak1 A() {
        ak1 ak1Var = this.zzd;
        return ak1Var == null ? ak1.D() : ak1Var;
    }

    public final /* synthetic */ void D(ak1 ak1Var) {
        this.zzd = ak1Var;
        this.zzb |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new xj1();
        }
        if (iD != 4) {
            return null;
        }
        return new wj1(zze);
    }

    public final int z() {
        return this.zzc;
    }
}
