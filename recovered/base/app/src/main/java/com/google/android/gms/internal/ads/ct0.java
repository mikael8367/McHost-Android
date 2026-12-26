package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 extends fp1 {
    private static final ct0 zzi;
    private long zzb;
    private long zzc;
    private boolean zzd;
    private long zze;
    private long zzf;
    private int zzh;
    private String zza = "";
    private String zzg = "";

    static {
        ct0 ct0Var = new ct0();
        zzi = ct0Var;
        fp1.t(ct0.class, ct0Var);
    }

    public static bt0 z() {
        return (bt0) zzi.p();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void B(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void C(long j) {
        this.zzc = j;
    }

    public final /* synthetic */ void D(boolean z2) {
        this.zzd = z2;
    }

    public final /* synthetic */ void E(long j) {
        this.zze = j;
    }

    public final /* synthetic */ void F(long j) {
        this.zzf = j;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzg = str;
    }

    public final /* synthetic */ void H(int i4) {
        this.zzh = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzi, "\u0004\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007\u0005\u0002\u0006\u0002\u0007Ȉ\b\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iD == 3) {
            return new ct0();
        }
        if (iD != 4) {
            return null;
        }
        return new bt0(zzi);
    }
}
