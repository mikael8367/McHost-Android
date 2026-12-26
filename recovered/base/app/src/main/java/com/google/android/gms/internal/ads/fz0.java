package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fz0 extends fp1 {
    private static final fz0 zzf;
    private int zza;
    private float zzc;
    private String zzb = "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1";
    private long zzd = 1000;
    private long zze = 60000;

    static {
        fz0 fz0Var = new fz0();
        zzf = fz0Var;
        fp1.t(fz0.class, fz0Var);
    }

    public static ez0 D() {
        return (ez0) zzf.p();
    }

    public static fz0 E() {
        return zzf;
    }

    public final float A() {
        return this.zzc;
    }

    public final long B() {
        return this.zzd;
    }

    public final long C() {
        return this.zze;
    }

    public final /* synthetic */ void F(float f10) {
        this.zza |= 2;
        this.zzc = f10;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new fz0();
        }
        if (iD != 4) {
            return null;
        }
        return new ez0(zzf);
    }

    public final String z() {
        return this.zzb;
    }
}
