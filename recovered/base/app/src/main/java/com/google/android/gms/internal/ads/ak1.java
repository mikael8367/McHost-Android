package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ak1 extends fp1 {
    private static final ak1 zzd;
    private int zza;
    private String zzb = "";
    private ij1 zzc;

    static {
        ak1 ak1Var = new ak1();
        zzd = ak1Var;
        fp1.t(ak1.class, ak1Var);
    }

    public static ak1 B(qo1 qo1Var, yo1 yo1Var) {
        return (ak1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static zj1 C() {
        return (zj1) zzd.p();
    }

    public static ak1 D() {
        return zzd;
    }

    public final ij1 A() {
        ij1 ij1Var = this.zzc;
        return ij1Var == null ? ij1.D() : ij1Var;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zzb = str;
    }

    public final /* synthetic */ void F(ij1 ij1Var) {
        Objects.requireNonNull(ij1Var);
        this.zzc = ij1Var;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ak1();
        }
        if (iD != 4) {
            return null;
        }
        return new zj1(zzd);
    }

    public final String z() {
        return this.zzb;
    }
}
