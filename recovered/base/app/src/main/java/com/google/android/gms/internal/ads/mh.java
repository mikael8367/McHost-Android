package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mh extends fp1 {
    private static final mh zze;
    private int zza;
    private rh zzb;
    private qo1 zzc;
    private qo1 zzd;

    static {
        mh mhVar = new mh();
        zze = mhVar;
        fp1.t(mh.class, mhVar);
    }

    public mh() {
        oo1 oo1Var = qo1.f12119b;
        this.zzc = oo1Var;
        this.zzd = oo1Var;
    }

    public static mh C(oo1 oo1Var, yo1 yo1Var) {
        return (mh) fp1.m(zze, oo1Var, yo1Var);
    }

    public static mh D(byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = fp1.x(zze, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (mh) fp1VarX;
    }

    public final qo1 A() {
        return this.zzc;
    }

    public final qo1 B() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new mh();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zze);
    }

    public final rh z() {
        rh rhVar = this.zzb;
        return rhVar == null ? rh.H() : rhVar;
    }
}
