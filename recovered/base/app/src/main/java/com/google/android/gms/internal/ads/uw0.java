package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uw0 extends fp1 {
    private static final uw0 zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private String zzd = "";
    private sw0 zze;

    static {
        uw0 uw0Var = new uw0();
        zzf = uw0Var;
        fp1.t(uw0.class, uw0Var);
    }

    public static tw0 z() {
        return (tw0) zzf.p();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void B(sw0 sw0Var) {
        this.zze = sw0Var;
        this.zza |= 8;
    }

    public final /* synthetic */ void C(int i4) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zza", "zzb", qd.A, "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new uw0();
        }
        if (iD != 4) {
            return null;
        }
        return new tw0(zzf);
    }
}
