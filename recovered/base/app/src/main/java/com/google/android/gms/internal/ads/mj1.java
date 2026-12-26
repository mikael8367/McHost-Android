package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mj1 extends fp1 {
    private static final mj1 zzf;
    private int zza;
    private gj1 zzb;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        mj1 mj1Var = new mj1();
        zzf = mj1Var;
        fp1.t(mj1.class, mj1Var);
    }

    public static lj1 B() {
        return (lj1) zzf.p();
    }

    public final int A() {
        return this.zzd;
    }

    public final /* synthetic */ void C(gj1 gj1Var) {
        this.zzb = gj1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void D(int i4) {
        this.zzd = i4;
    }

    public final int E() {
        int i4 = this.zzc;
        int i10 = 2;
        if (i4 != 0) {
            if (i4 == 1) {
                i10 = 3;
            } else if (i4 != 2) {
                i10 = i4 != 3 ? 0 : 5;
            } else {
                i10 = 4;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final int F() {
        int iF = bp1.f(this.zze);
        if (iF == 0) {
            return 1;
        }
        return iF;
    }

    public final void G(int i4) {
        if (i4 != 1) {
            this.zzc = i4 - 2;
        } else {
            np1.a();
            throw null;
        }
    }

    public final /* synthetic */ void H(int i4) {
        this.zze = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new mj1();
        }
        if (iD != 4) {
            return null;
        }
        return new lj1(zzf);
    }

    public final gj1 z() {
        gj1 gj1Var = this.zzb;
        return gj1Var == null ? gj1.C() : gj1Var;
    }
}
