package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h01 extends fp1 {
    private static final h01 zzf;
    private int zza;
    private Object zzc;
    private int zzd;
    private int zzb = 0;
    private jp1 zze = gp1.f8340e;

    static {
        h01 h01Var = new h01();
        zzf = h01Var;
        fp1.t(h01.class, h01Var);
    }

    public static h01 D(oo1 oo1Var) throws qp1 {
        h01 h01Var = zzf;
        yo1 yo1Var = yo1.f15347a;
        int i4 = jo1.f9456a;
        fp1 fp1VarM = fp1.m(h01Var, oo1Var, yo1.f15348b);
        fp1.y(fp1VarM);
        return (h01) fp1VarM;
    }

    public static h01 E(byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = fp1.x(zzf, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (h01) fp1VarX;
    }

    public static g01 F() {
        return (g01) zzf.p();
    }

    public static h01 G() {
        return zzf;
    }

    public final ph A() {
        return this.zzb == 2 ? (ph) this.zzc : ph.C();
    }

    public final lh B() {
        lh lhVarA = lh.a(this.zzd);
        return lhVarA == null ? lh.UNSUPPORTED : lhVarA;
    }

    public final List C() {
        return this.zze;
    }

    public final /* synthetic */ void H(rh rhVar) {
        Objects.requireNonNull(rhVar);
        this.zzc = rhVar;
        this.zzb = 1;
    }

    public final /* synthetic */ void I(ph phVar) {
        Objects.requireNonNull(phVar);
        this.zzc = phVar;
        this.zzb = 2;
    }

    public final void J(lh lhVar) {
        this.zzd = lhVar.f10224a;
        this.zza |= 1;
    }

    public final void K(jp1 jp1Var) {
        RandomAccess randomAccess = this.zze;
        if (!((io1) randomAccess).f9117a) {
            gp1 gp1Var = (gp1) randomAccess;
            int i4 = gp1Var.f8342c;
            this.zze = gp1Var.zzh(i4 + i4);
        }
        ho1.e(jp1Var, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003᠌\u0000\u0004'", new Object[]{"zzc", "zzb", "zza", rh.class, ph.class, "zzd", qd.f12006p, "zze"});
        }
        if (iD == 3) {
            return new h01();
        }
        if (iD != 4) {
            return null;
        }
        return new g01(zzf);
    }

    public final rh z() {
        return this.zzb == 1 ? (rh) this.zzc : rh.H();
    }
}
