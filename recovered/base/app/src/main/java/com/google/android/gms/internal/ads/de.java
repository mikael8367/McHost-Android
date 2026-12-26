package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class de extends fp1 {
    private static final de zze;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;
    private int zzd = 1000;

    static {
        de deVar = new de();
        zze = deVar;
        fp1.t(de.class, deVar);
    }

    public static ce z() {
        return (ce) zze.p();
    }

    public final /* synthetic */ void A(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final void B(int i4) {
        this.zzc = hc.l(i4);
        this.zza |= 2;
    }

    public final void C(int i4) {
        this.zzd = hc.l(i4);
        this.zza |= 4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.f12004n;
            return new fq1(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zza", "zzb", "zzc", qdVar, "zzd", qdVar});
        }
        if (iD == 3) {
            return new de();
        }
        if (iD != 4) {
            return null;
        }
        return new ce(zze);
    }
}
