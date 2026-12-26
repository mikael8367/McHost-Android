package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wh1 extends fp1 {
    private static final wh1 zzd;
    private int zza;
    private yh1 zzb;
    private int zzc;

    static {
        wh1 wh1Var = new wh1();
        zzd = wh1Var;
        fp1.t(wh1.class, wh1Var);
    }

    public static wh1 B(qo1 qo1Var, yo1 yo1Var) {
        return (wh1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static vh1 C() {
        return (vh1) zzd.p();
    }

    public final int A() {
        return this.zzc;
    }

    public final /* synthetic */ void D(yh1 yh1Var) {
        this.zzb = yh1Var;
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
            return new wh1();
        }
        if (iD != 4) {
            return null;
        }
        return new vh1(zzd);
    }

    public final yh1 z() {
        yh1 yh1Var = this.zzb;
        return yh1Var == null ? yh1.B() : yh1Var;
    }
}
