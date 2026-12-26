package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rh extends fp1 {
    private static final rh zzg;
    private int zza;
    private String zzb = "";
    private String zzc = "";
    private long zzd;
    private long zze;
    private long zzf;

    static {
        rh rhVar = new rh();
        zzg = rhVar;
        fp1.t(rh.class, rhVar);
    }

    public static rh E(oo1 oo1Var) {
        rh rhVar = zzg;
        yo1 yo1Var = yo1.f15347a;
        int i4 = jo1.f9456a;
        fp1 fp1VarM = fp1.m(rhVar, oo1Var, yo1.f15348b);
        fp1.y(fp1VarM);
        return (rh) fp1VarM;
    }

    public static rh F(oo1 oo1Var, yo1 yo1Var) {
        return (rh) fp1.m(zzg, oo1Var, yo1Var);
    }

    public static qh G() {
        return (qh) zzg.p();
    }

    public static rh H() {
        return zzg;
    }

    public final String A() {
        return this.zzc;
    }

    public final long B() {
        return this.zzd;
    }

    public final long C() {
        return this.zze;
    }

    public final long D() {
        return this.zzf;
    }

    public final /* synthetic */ void I(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    public final /* synthetic */ void J(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void K(long j) {
        this.zza |= 4;
        this.zzd = j;
    }

    public final /* synthetic */ void L(long j) {
        this.zza |= 8;
        this.zze = j;
    }

    public final /* synthetic */ void M(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzg, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iD == 3) {
            return new rh();
        }
        if (iD != 4) {
            return null;
        }
        return new qh(zzg);
    }

    public final String z() {
        return this.zzb;
    }
}
