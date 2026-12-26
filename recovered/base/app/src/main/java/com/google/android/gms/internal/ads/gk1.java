package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gk1 extends fp1 {
    private static final gk1 zzb;
    private int zza;

    static {
        gk1 gk1Var = new gk1();
        zzb = gk1Var;
        fp1.t(gk1.class, gk1Var);
    }

    public static fk1 A() {
        return (fk1) zzb.p();
    }

    public static gk1 B() {
        return zzb;
    }

    public final /* synthetic */ void C(xi1 xi1Var) {
        this.zza = xi1Var.zza();
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new gk1();
        }
        if (iD != 4) {
            return null;
        }
        return new fk1(zzb);
    }

    public final xi1 z() {
        xi1 xi1VarA = xi1.a(this.zza);
        return xi1VarA == null ? xi1.UNRECOGNIZED : xi1VarA;
    }
}
