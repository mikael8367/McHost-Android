package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class si1 extends fp1 {
    private static final si1 zzb;
    private int zza;

    static {
        si1 si1Var = new si1();
        zzb = si1Var;
        fp1.t(si1.class, si1Var);
    }

    public static si1 A(qo1 qo1Var, yo1 yo1Var) {
        return (si1) fp1.m(zzb, qo1Var, yo1Var);
    }

    public static si1 B() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new si1();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzb);
    }

    public final int z() {
        return this.zza;
    }
}
