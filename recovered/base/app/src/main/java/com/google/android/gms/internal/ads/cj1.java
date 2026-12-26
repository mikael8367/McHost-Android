package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cj1 extends fp1 {
    private static final cj1 zze;
    private int zza;
    private ej1 zzb;
    private int zzc;
    private int zzd;

    static {
        cj1 cj1Var = new cj1();
        zze = cj1Var;
        fp1.t(cj1.class, cj1Var);
    }

    public static cj1 C(qo1 qo1Var, yo1 yo1Var) {
        return (cj1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static bj1 D() {
        return (bj1) zze.p();
    }

    public static cj1 E() {
        return zze;
    }

    public final int A() {
        return this.zzc;
    }

    public final int B() {
        return this.zzd;
    }

    public final /* synthetic */ void F(ej1 ej1Var) {
        this.zzb = ej1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void G(int i4) {
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new cj1();
        }
        if (iD != 4) {
            return null;
        }
        return new bj1(zze);
    }

    public final ej1 z() {
        ej1 ej1Var = this.zzb;
        return ej1Var == null ? ej1.C() : ej1Var;
    }
}
