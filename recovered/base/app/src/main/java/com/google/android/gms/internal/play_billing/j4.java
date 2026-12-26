package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends c2 {
    private static final j4 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        j4 j4Var = new j4();
        zzb = j4Var;
        c2.f(j4.class, j4Var);
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new j4();
        }
        if (i10 == 4) {
            return new a1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
