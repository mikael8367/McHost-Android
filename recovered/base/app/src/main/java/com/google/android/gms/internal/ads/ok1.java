package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ok1 extends fp1 {
    private static final ok1 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        ok1 ok1Var = new ok1();
        zzd = ok1Var;
        fp1.t(ok1.class, ok1Var);
    }

    public static nk1 C() {
        return (nk1) zzd.p();
    }

    public static ok1 D() {
        return zzd;
    }

    public final xi1 A() {
        xi1 xi1VarA = xi1.a(this.zzb);
        return xi1VarA == null ? xi1.UNRECOGNIZED : xi1VarA;
    }

    public final int B() {
        return this.zzc;
    }

    public final /* synthetic */ void E(xi1 xi1Var) {
        this.zza = xi1Var.zza();
    }

    public final /* synthetic */ void F(xi1 xi1Var) {
        this.zzb = xi1Var.zza();
    }

    public final /* synthetic */ void G(int i4) {
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ok1();
        }
        if (iD != 4) {
            return null;
        }
        return new nk1(zzd);
    }

    public final xi1 z() {
        xi1 xi1VarA = xi1.a(this.zza);
        return xi1VarA == null ? xi1.UNRECOGNIZED : xi1VarA;
    }
}
