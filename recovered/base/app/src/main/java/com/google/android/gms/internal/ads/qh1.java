package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qh1 extends fp1 {
    private static final qh1 zzd;
    private int zza;
    private sh1 zzb;
    private int zzc;

    static {
        qh1 qh1Var = new qh1();
        zzd = qh1Var;
        fp1.t(qh1.class, qh1Var);
    }

    public static ph1 B() {
        return (ph1) zzd.p();
    }

    public static qh1 C() {
        return zzd;
    }

    public final int A() {
        return this.zzc;
    }

    public final /* synthetic */ void D(sh1 sh1Var) {
        this.zzb = sh1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void E(int i4) {
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new qh1();
        }
        if (iD != 4) {
            return null;
        }
        return new ph1(zzd);
    }

    public final sh1 z() {
        sh1 sh1Var = this.zzb;
        return sh1Var == null ? sh1.B() : sh1Var;
    }
}
