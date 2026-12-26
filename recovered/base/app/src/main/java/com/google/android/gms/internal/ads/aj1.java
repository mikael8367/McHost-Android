package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aj1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final aj1 zzf;
    private int zzb;
    private int zzc;
    private ej1 zzd;
    private qo1 zze = qo1.f12119b;

    static {
        aj1 aj1Var = new aj1();
        zzf = aj1Var;
        fp1.t(aj1.class, aj1Var);
    }

    public static aj1 C(qo1 qo1Var, yo1 yo1Var) {
        return (aj1) fp1.m(zzf, qo1Var, yo1Var);
    }

    public static yi1 D() {
        return (yi1) zzf.p();
    }

    public static aj1 E() {
        return zzf;
    }

    public final ej1 A() {
        ej1 ej1Var = this.zzd;
        return ej1Var == null ? ej1.C() : ej1Var;
    }

    public final qo1 B() {
        return this.zze;
    }

    public final /* synthetic */ void F(ej1 ej1Var) {
        this.zzd = ej1Var;
        this.zzb |= 1;
    }

    public final /* synthetic */ void G(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zze = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new aj1();
        }
        if (iD != 4) {
            return null;
        }
        return new yi1(zzf);
    }

    public final int z() {
        return this.zzc;
    }
}
