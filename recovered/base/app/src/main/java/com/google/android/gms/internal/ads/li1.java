package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class li1 extends fp1 {
    private static final li1 zzd;
    private int zza;
    private ni1 zzb;
    private int zzc;

    static {
        li1 li1Var = new li1();
        zzd = li1Var;
        fp1.t(li1.class, li1Var);
    }

    public static li1 A(qo1 qo1Var, yo1 yo1Var) {
        return (li1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static ki1 B() {
        return (ki1) zzd.p();
    }

    public final /* synthetic */ void C(ni1 ni1Var) {
        this.zzb = ni1Var;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0000\u0003\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new li1();
        }
        if (iD != 4) {
            return null;
        }
        return new ki1(zzd);
    }

    public final ni1 z() {
        ni1 ni1Var = this.zzb;
        return ni1Var == null ? ni1.B() : ni1Var;
    }
}
