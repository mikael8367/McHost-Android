package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fh extends fp1 {
    private static final fh zzj;
    private int zza;
    private long zzc;
    private long zzf;
    private int zzh;
    private int zzi;
    private qo1 zzb = qo1.f12119b;
    private String zzd = "";
    private String zze = "";
    private String zzg = "";

    static {
        fh fhVar = new fh();
        zzj = fhVar;
        fp1.t(fh.class, fhVar);
    }

    public static eh z() {
        return (eh) zzj.p();
    }

    public final /* synthetic */ void A(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 1;
        this.zzb = qo1Var;
    }

    public final /* synthetic */ void B(long j) {
        this.zza |= 2;
        this.zzc = j;
    }

    public final /* synthetic */ void C(String str) {
        String str2 = Build.MODEL;
        Objects.requireNonNull(str2);
        this.zza |= 4;
        this.zzd = str2;
    }

    public final /* synthetic */ void D(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    public final /* synthetic */ void E(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzg = str;
    }

    public final /* synthetic */ void G(int i4) {
        this.zzh = 1;
        this.zza |= 64;
    }

    public final void H(int i4) {
        this.zzi = i4 - 2;
        this.zza |= 128;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzj, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ည\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဈ\u0005\u0007ဌ\u0006\bဌ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iD == 3) {
            return new fh();
        }
        if (iD != 4) {
            return null;
        }
        return new eh(zzj);
    }
}
