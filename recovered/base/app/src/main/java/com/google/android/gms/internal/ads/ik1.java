package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ik1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final ik1 zzk;
    private int zzb;
    private int zzc;
    private kk1 zzd;
    private qo1 zze;
    private qo1 zzf;
    private qo1 zzg;
    private qo1 zzh;
    private qo1 zzi;
    private qo1 zzj;

    static {
        ik1 ik1Var = new ik1();
        zzk = ik1Var;
        fp1.t(ik1.class, ik1Var);
    }

    public ik1() {
        oo1 oo1Var = qo1.f12119b;
        this.zze = oo1Var;
        this.zzf = oo1Var;
        this.zzg = oo1Var;
        this.zzh = oo1Var;
        this.zzi = oo1Var;
        this.zzj = oo1Var;
    }

    public static ik1 H(qo1 qo1Var, yo1 yo1Var) {
        return (ik1) fp1.m(zzk, qo1Var, yo1Var);
    }

    public static hk1 I() {
        return (hk1) zzk.p();
    }

    public final kk1 A() {
        kk1 kk1Var = this.zzd;
        return kk1Var == null ? kk1.F() : kk1Var;
    }

    public final qo1 B() {
        return this.zze;
    }

    public final qo1 C() {
        return this.zzf;
    }

    public final qo1 D() {
        return this.zzg;
    }

    public final qo1 E() {
        return this.zzh;
    }

    public final qo1 F() {
        return this.zzi;
    }

    public final qo1 G() {
        return this.zzj;
    }

    public final /* synthetic */ void J(int i4) {
        this.zzc = 0;
    }

    public final /* synthetic */ void K(kk1 kk1Var) {
        this.zzd = kk1Var;
        this.zzb |= 1;
    }

    public final /* synthetic */ void L(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zze = oo1Var;
    }

    public final /* synthetic */ void M(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zzf = oo1Var;
    }

    public final /* synthetic */ void N(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zzg = oo1Var;
    }

    public final /* synthetic */ void O(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zzh = oo1Var;
    }

    public final /* synthetic */ void P(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zzi = oo1Var;
    }

    public final /* synthetic */ void Q(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zzj = oo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzk, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (iD == 3) {
            return new ik1();
        }
        if (iD != 4) {
            return null;
        }
        return new hk1(zzk);
    }

    public final int z() {
        return this.zzc;
    }
}
