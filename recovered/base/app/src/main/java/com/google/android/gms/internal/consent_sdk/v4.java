package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v4 extends q5 {
    private static final v4 zzb;
    private int zzd;
    private t4 zze;
    private u4 zzf;
    private s4 zzg;
    private int zzh;

    static {
        v4 v4Var = new v4();
        zzb = v4Var;
        q5.l(v4.class, v4Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j6(zzb, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0000\u0005᠌\u0003", new Object[]{"zzd", "zzf", "zzg", "zze", "zzh", m4.Q});
        }
        if (i10 == 3) {
            return new v4();
        }
        if (i10 == 4) {
            return new v3(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
