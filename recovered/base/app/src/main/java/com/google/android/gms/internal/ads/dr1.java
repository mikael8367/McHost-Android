package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dr1 extends fp1 {
    private static final dr1 zzd;
    private int zza;
    private long zzb;
    private long zzc;

    static {
        dr1 dr1Var = new dr1();
        zzd = dr1Var;
        fp1.t(dr1.class, dr1Var);
    }

    public static cr1 z() {
        return (cr1) zzd.p();
    }

    public final /* synthetic */ void A(int i4) {
        this.zza = i4;
    }

    public final /* synthetic */ void B(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void C(long j) {
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new dr1();
        }
        if (iD != 4) {
            return null;
        }
        return new cr1(zzd);
    }
}
