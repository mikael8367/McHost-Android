package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ej1 extends fp1 {
    private static final ej1 zzc;
    private int zza;
    private int zzb;

    static {
        ej1 ej1Var = new ej1();
        zzc = ej1Var;
        fp1.t(ej1.class, ej1Var);
    }

    public static dj1 B() {
        return (dj1) zzc.p();
    }

    public static ej1 C() {
        return zzc;
    }

    public final int A() {
        return this.zzb;
    }

    public final /* synthetic */ void D(xi1 xi1Var) {
        this.zza = xi1Var.zza();
    }

    public final /* synthetic */ void E(int i4) {
        this.zzb = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new ej1();
        }
        if (iD != 4) {
            return null;
        }
        return new dj1(zzc);
    }

    public final xi1 z() {
        xi1 xi1VarA = xi1.a(this.zza);
        return xi1VarA == null ? xi1.UNRECOGNIZED : xi1VarA;
    }
}
