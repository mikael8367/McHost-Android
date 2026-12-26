package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends fp1 {
    private static final mh1 zzd;
    private int zza;
    private qh1 zzb;
    private cj1 zzc;

    static {
        mh1 mh1Var = new mh1();
        zzd = mh1Var;
        fp1.t(mh1.class, mh1Var);
    }

    public static mh1 B(qo1 qo1Var, yo1 yo1Var) {
        return (mh1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static lh1 C() {
        return (lh1) zzd.p();
    }

    public final cj1 A() {
        cj1 cj1Var = this.zzc;
        return cj1Var == null ? cj1.E() : cj1Var;
    }

    public final /* synthetic */ void D(qh1 qh1Var) {
        this.zzb = qh1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void E(cj1 cj1Var) {
        this.zzc = cj1Var;
        this.zza |= 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new mh1();
        }
        if (iD != 4) {
            return null;
        }
        return new lh1(zzd);
    }

    public final qh1 z() {
        qh1 qh1Var = this.zzb;
        return qh1Var == null ? qh1.C() : qh1Var;
    }
}
