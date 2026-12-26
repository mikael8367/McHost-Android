package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xs0 extends fp1 {
    private static final xs0 zzc;
    private int zza;
    private ts0 zzb;

    static {
        xs0 xs0Var = new xs0();
        zzc = xs0Var;
        fp1.t(xs0.class, xs0Var);
    }

    public static ws0 z() {
        return (ws0) zzc.p();
    }

    public final /* synthetic */ void A(ts0 ts0Var) {
        this.zzb = ts0Var;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new xs0();
        }
        if (iD != 4) {
            return null;
        }
        return new ws0(zzc);
    }
}
