package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bl extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final bl zzf;
    private int zzc;
    private boolean zzd;
    private int zze;

    static {
        bl blVar = new bl();
        zzf = blVar;
        fp1.t(bl.class, blVar);
    }

    public static al A() {
        return (al) zzf.p();
    }

    public final void B(boolean z2) {
        this.zzc |= 1;
        this.zzd = z2;
    }

    public final void C(int i4) {
        this.zzc |= 2;
        this.zze = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new bl();
        }
        if (iD != 4) {
            return null;
        }
        return new al(zzf);
    }

    public final boolean z() {
        return this.zzd;
    }
}
