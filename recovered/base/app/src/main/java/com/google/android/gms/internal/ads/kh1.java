package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kh1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final kh1 zzf;
    private int zzb;
    private int zzc;
    private oh1 zzd;
    private aj1 zze;

    static {
        kh1 kh1Var = new kh1();
        zzf = kh1Var;
        fp1.t(kh1.class, kh1Var);
    }

    public static kh1 C(qo1 qo1Var, yo1 yo1Var) {
        return (kh1) fp1.m(zzf, qo1Var, yo1Var);
    }

    public static jh1 D() {
        return (jh1) zzf.p();
    }

    public final oh1 A() {
        oh1 oh1Var = this.zzd;
        return oh1Var == null ? oh1.D() : oh1Var;
    }

    public final aj1 B() {
        aj1 aj1Var = this.zze;
        return aj1Var == null ? aj1.E() : aj1Var;
    }

    public final /* synthetic */ void E(oh1 oh1Var) {
        this.zzd = oh1Var;
        this.zzb |= 1;
    }

    public final /* synthetic */ void F(aj1 aj1Var) {
        this.zze = aj1Var;
        this.zzb |= 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new kh1();
        }
        if (iD != 4) {
            return null;
        }
        return new jh1(zzf);
    }

    public final int z() {
        return this.zzc;
    }
}
