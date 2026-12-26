package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class re extends fp1 {
    private static final re zzf;
    private int zza;
    private qo1 zzb;
    private qo1 zzc;
    private qo1 zzd;
    private qo1 zze;

    static {
        re reVar = new re();
        zzf = reVar;
        fp1.t(re.class, reVar);
    }

    public re() {
        oo1 oo1Var = qo1.f12119b;
        this.zzb = oo1Var;
        this.zzc = oo1Var;
        this.zzd = oo1Var;
        this.zze = oo1Var;
    }

    public static re D(byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = fp1.x(zzf, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (re) fp1VarX;
    }

    public static qe E() {
        return (qe) zzf.p();
    }

    public final qo1 A() {
        return this.zzc;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final qo1 C() {
        return this.zze;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 1;
        this.zzb = qo1Var;
    }

    public final /* synthetic */ void G(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 2;
        this.zzc = qo1Var;
    }

    public final /* synthetic */ void H(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 4;
        this.zzd = qo1Var;
    }

    public final /* synthetic */ void I(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 8;
        this.zze = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new re();
        }
        if (iD != 4) {
            return null;
        }
        return new qe(zzf);
    }

    public final qo1 z() {
        return this.zzb;
    }
}
