package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ih extends fp1 {
    private static final ih zzc;
    private int zza;
    private pd zzb;

    static {
        ih ihVar = new ih();
        zzc = ihVar;
        fp1.t(ih.class, ihVar);
    }

    public static hh z() {
        return (hh) zzc.p();
    }

    public final /* synthetic */ void A(pd pdVar) {
        this.zzb = pdVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new ih();
        }
        if (iD != 4) {
            return null;
        }
        return new hh(zzc);
    }
}
