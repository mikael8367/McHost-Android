package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 extends fp1 {
    private static final fs1 zzj;
    private int zza;
    private long zzc;
    private boolean zzd;
    private int zze;
    private boolean zzh;
    private boolean zzi;
    private String zzb = "";
    private String zzf = "";
    private String zzg = "";

    static {
        fs1 fs1Var = new fs1();
        zzj = fs1Var;
        fp1.t(fs1.class, fs1Var);
    }

    public static es1 z() {
        return (es1) zzj.p();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    public final /* synthetic */ void B(long j) {
        this.zza |= 2;
        this.zzc = j;
    }

    public final /* synthetic */ void C(boolean z2) {
        this.zza |= 4;
        this.zzd = z2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzj, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", gr1.f8361n, "zzf", "zzg", "zzh", "zzi"});
        }
        if (iD == 3) {
            return new fs1();
        }
        if (iD != 4) {
            return null;
        }
        return new es1(zzj);
    }
}
