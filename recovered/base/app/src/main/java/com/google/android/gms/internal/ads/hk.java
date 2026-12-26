package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final hk zzh;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        hk hkVar = new hk();
        zzh = hkVar;
        fp1.t(hk.class, hkVar);
    }

    public static gk A() {
        return (gk) zzh.p();
    }

    public final void B(int i4) {
        this.zzd |= 1;
        this.zze = i4;
    }

    public final void C(int i4) {
        this.zzd |= 2;
        this.zzf = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (iD == 3) {
            return new hk();
        }
        if (iD != 4) {
            return null;
        }
        return new gk(zzh);
    }

    public final void z(int i4) {
        this.zzd |= 4;
        this.zzg = i4;
    }
}
