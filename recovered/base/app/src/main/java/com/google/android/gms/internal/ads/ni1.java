package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ni1 extends fp1 {
    private static final ni1 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        ni1 ni1Var = new ni1();
        zzd = ni1Var;
        fp1.t(ni1.class, ni1Var);
    }

    public static mi1 A() {
        return (mi1) zzd.p();
    }

    public static ni1 B() {
        return zzd;
    }

    public final /* synthetic */ void C(xi1 xi1Var) {
        this.zza = xi1Var.zza();
    }

    public final int D() {
        int i4 = this.zzb;
        int i10 = 2;
        if (i4 != 0) {
            if (i4 == 2) {
                i10 = 4;
            } else if (i4 == 3) {
                i10 = 5;
            } else if (i4 != 4) {
                i10 = i4 != 5 ? 0 : 7;
            } else {
                i10 = 6;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final int E() {
        int i4 = this.zzc;
        int i10 = 2;
        if (i4 != 0) {
            if (i4 != 1) {
                i10 = i4 != 2 ? 0 : 4;
            } else {
                i10 = 3;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final /* synthetic */ void F(int i4) {
        this.zzb = i4 - 2;
    }

    public final /* synthetic */ void G(int i4) {
        this.zzc = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ni1();
        }
        if (iD != 4) {
            return null;
        }
        return new mi1(zzd);
    }

    public final xi1 z() {
        xi1 xi1VarA = xi1.a(this.zza);
        return xi1VarA == null ? xi1.UNRECOGNIZED : xi1VarA;
    }
}
