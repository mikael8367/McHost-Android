package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bl1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final bl1 zzd;
    private int zzb;
    private qo1 zzc = qo1.f12119b;

    static {
        bl1 bl1Var = new bl1();
        zzd = bl1Var;
        fp1.t(bl1.class, bl1Var);
    }

    public static bl1 B(qo1 qo1Var, yo1 yo1Var) {
        return (bl1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static al1 C() {
        return (al1) zzd.p();
    }

    public final qo1 A() {
        return this.zzc;
    }

    public final /* synthetic */ void D(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzc = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zzc"});
        }
        if (iD == 3) {
            return new bl1();
        }
        if (iD != 4) {
            return null;
        }
        return new al1(zzd);
    }

    public final int z() {
        return this.zzb;
    }
}
