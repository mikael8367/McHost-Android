package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final sk zzh;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        sk skVar = new sk();
        zzh = skVar;
        fp1.t(sk.class, skVar);
    }

    public static rk A() {
        return (rk) zzh.p();
    }

    public final void B(boolean z2) {
        this.zzd |= 1;
        this.zze = z2;
    }

    public final void C(boolean z2) {
        this.zzd |= 2;
        this.zzf = z2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (iD == 3) {
            return new sk();
        }
        if (iD != 4) {
            return null;
        }
        return new rk(zzh);
    }

    public final void z(int i4) {
        this.zzd |= 4;
        this.zzg = i4;
    }
}
