package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dh extends fp1 {
    private static final dh zze;
    private int zza;
    private int zzb;
    private String zzc = "";
    private jp1 zzd = gp1.f8340e;

    static {
        dh dhVar = new dh();
        zze = dhVar;
        fp1.t(dh.class, dhVar);
    }

    public static ch z() {
        return (ch) zze.p();
    }

    public final /* synthetic */ void A(int i4) {
        this.zzb = 15;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003'", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new dh();
        }
        if (iD != 4) {
            return null;
        }
        return new ch(zze);
    }
}
