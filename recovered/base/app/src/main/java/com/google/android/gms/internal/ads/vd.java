package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vd extends fp1 {
    private static final vd zzg;
    private int zza;
    private boolean zzb;
    private int zzc = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;

    static {
        vd vdVar = new vd();
        zzg = vdVar;
        fp1.t(vd.class, vdVar);
    }

    public static vd C() {
        return zzg;
    }

    public final int A() {
        return this.zzc;
    }

    public final boolean B() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzg, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iD == 3) {
            return new vd();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzg);
    }

    public final boolean z() {
        return this.zzb;
    }
}
