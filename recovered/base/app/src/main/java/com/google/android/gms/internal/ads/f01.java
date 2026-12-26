package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f01 extends fp1 {
    private static final f01 zzf;
    private int zza;
    private h01 zzb;
    private qo1 zzc;
    private qo1 zzd;
    private int zze;

    static {
        f01 f01Var = new f01();
        zzf = f01Var;
        fp1.t(f01.class, f01Var);
    }

    public f01() {
        oo1 oo1Var = qo1.f12119b;
        this.zzc = oo1Var;
        this.zzd = oo1Var;
    }

    public static e01 C() {
        return (e01) zzf.p();
    }

    public final qo1 A() {
        return this.zzc;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final /* synthetic */ void D(h01 h01Var) {
        this.zzb = h01Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void E(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 2;
        this.zzc = qo1Var;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 4;
        this.zzd = qo1Var;
    }

    public final int G() {
        int iA = yv0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final /* synthetic */ void H(int i4) {
        this.zze = i4 - 1;
        this.zza |= 8;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", qd.C});
        }
        if (iD == 3) {
            return new f01();
        }
        if (iD != 4) {
            return null;
        }
        return new e01(zzf);
    }

    public final h01 z() {
        h01 h01Var = this.zzb;
        return h01Var == null ? h01.G() : h01Var;
    }
}
