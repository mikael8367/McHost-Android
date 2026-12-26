package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xe extends fp1 {
    private static final xe zze;
    private int zza;
    private long zzb;
    private String zzc = "";
    private qo1 zzd = qo1.f12119b;

    static {
        xe xeVar = new xe();
        zze = xeVar;
        fp1.t(xe.class, xeVar);
    }

    public static xe F() {
        return zze;
    }

    public final long A() {
        return this.zzb;
    }

    public final boolean B() {
        return (this.zza & 2) != 0;
    }

    public final String C() {
        return this.zzc;
    }

    public final boolean D() {
        return (this.zza & 4) != 0;
    }

    public final qo1 E() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new xe();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zze);
    }

    public final boolean z() {
        return (this.zza & 1) != 0;
    }
}
