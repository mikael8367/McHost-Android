package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nh extends fp1 {
    private static final nh zzd;
    private int zza;
    private ph zzb;
    private qo1 zzc = qo1.f12119b;

    static {
        nh nhVar = new nh();
        zzd = nhVar;
        fp1.t(nh.class, nhVar);
    }

    public static nh D() {
        return zzd;
    }

    public final ph A() {
        ph phVar = this.zzb;
        return phVar == null ? ph.C() : phVar;
    }

    public final boolean B() {
        return (this.zza & 2) != 0;
    }

    public final qo1 C() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new nh();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }

    public final boolean z() {
        return (this.zza & 1) != 0;
    }
}
