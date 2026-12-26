package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uk1 extends fp1 {
    private static final uk1 zze;
    private int zza;
    private int zzb;
    private zk1 zzc;
    private qo1 zzd = qo1.f12119b;

    static {
        uk1 uk1Var = new uk1();
        zze = uk1Var;
        fp1.t(uk1.class, uk1Var);
    }

    public static uk1 C(qo1 qo1Var, yo1 yo1Var) {
        return (uk1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static tk1 D() {
        return (tk1) zze.p();
    }

    public final zk1 A() {
        zk1 zk1Var = this.zzc;
        return zk1Var == null ? zk1.B() : zk1Var;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final /* synthetic */ void E(zk1 zk1Var) {
        this.zzc = zk1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzd = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new uk1();
        }
        if (iD != 4) {
            return null;
        }
        return new tk1(zze);
    }

    public final int z() {
        return this.zzb;
    }
}
