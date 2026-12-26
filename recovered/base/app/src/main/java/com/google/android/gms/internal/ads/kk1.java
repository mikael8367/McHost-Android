package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kk1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final kk1 zzg;
    private int zzb;
    private int zzc;
    private gk1 zzd;
    private qo1 zze;
    private qo1 zzf;

    static {
        kk1 kk1Var = new kk1();
        zzg = kk1Var;
        fp1.t(kk1.class, kk1Var);
    }

    public kk1() {
        oo1 oo1Var = qo1.f12119b;
        this.zze = oo1Var;
        this.zzf = oo1Var;
    }

    public static kk1 D(qo1 qo1Var, yo1 yo1Var) {
        return (kk1) fp1.m(zzg, qo1Var, yo1Var);
    }

    public static jk1 E() {
        return (jk1) zzg.p();
    }

    public static kk1 F() {
        return zzg;
    }

    public final gk1 A() {
        gk1 gk1Var = this.zzd;
        return gk1Var == null ? gk1.B() : gk1Var;
    }

    public final qo1 B() {
        return this.zze;
    }

    public final qo1 C() {
        return this.zzf;
    }

    public final /* synthetic */ void G(gk1 gk1Var) {
        this.zzd = gk1Var;
        this.zzb |= 1;
    }

    public final /* synthetic */ void H(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zze = qo1Var;
    }

    public final /* synthetic */ void I(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzf = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzg, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iD == 3) {
            return new kk1();
        }
        if (iD != 4) {
            return null;
        }
        return new jk1(zzg);
    }

    public final int z() {
        return this.zzc;
    }
}
