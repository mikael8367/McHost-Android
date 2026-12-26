package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 extends fp1 {
    private static final bs1 zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private qo1 zzd;
    private qo1 zze;

    static {
        bs1 bs1Var = new bs1();
        zzf = bs1Var;
        fp1.t(bs1.class, bs1Var);
    }

    public bs1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzd = oo1Var;
        this.zze = oo1Var;
    }

    public static as1 z() {
        return (as1) zzf.p();
    }

    public final /* synthetic */ void A(String str) {
        this.zza |= 2;
        this.zzc = "image/png";
    }

    public final /* synthetic */ void B(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 4;
        this.zzd = qo1Var;
    }

    public final /* synthetic */ void C(int i4) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", gr1.f8358k, "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new bs1();
        }
        if (iD != 4) {
            return null;
        }
        return new as1(zzf);
    }
}
