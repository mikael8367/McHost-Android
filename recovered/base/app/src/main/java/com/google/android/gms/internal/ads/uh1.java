package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uh1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final uh1 zzf;
    private int zzb;
    private int zzc;
    private yh1 zzd;
    private qo1 zze = qo1.f12119b;

    static {
        uh1 uh1Var = new uh1();
        zzf = uh1Var;
        fp1.t(uh1.class, uh1Var);
    }

    public static uh1 C(qo1 qo1Var, yo1 yo1Var) {
        return (uh1) fp1.m(zzf, qo1Var, yo1Var);
    }

    public static th1 D() {
        return (th1) zzf.p();
    }

    public final yh1 A() {
        yh1 yh1Var = this.zzd;
        return yh1Var == null ? yh1.B() : yh1Var;
    }

    public final qo1 B() {
        return this.zze;
    }

    public final /* synthetic */ void E(yh1 yh1Var) {
        this.zzd = yh1Var;
        this.zzb |= 1;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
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
            return new uh1();
        }
        if (iD != 4) {
            return null;
        }
        return new th1(zzf);
    }

    public final int z() {
        return this.zzc;
    }
}
