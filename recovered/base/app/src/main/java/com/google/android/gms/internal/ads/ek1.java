package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ek1 extends fp1 {
    private static final ek1 zze;
    private int zza;
    private gk1 zzb;
    private int zzc;
    private qo1 zzd = qo1.f12119b;

    static {
        ek1 ek1Var = new ek1();
        zze = ek1Var;
        fp1.t(ek1.class, ek1Var);
    }

    public static ek1 C(qo1 qo1Var, yo1 yo1Var) {
        return (ek1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static dk1 D() {
        return (dk1) zze.p();
    }

    public final int A() {
        return this.zzc;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final /* synthetic */ void E(gk1 gk1Var) {
        this.zzb = gk1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void F(int i4) {
        this.zzc = i4;
    }

    public final /* synthetic */ void G(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzd = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new ek1();
        }
        if (iD != 4) {
            return null;
        }
        return new dk1(zze);
    }

    public final gk1 z() {
        gk1 gk1Var = this.zzb;
        return gk1Var == null ? gk1.B() : gk1Var;
    }
}
