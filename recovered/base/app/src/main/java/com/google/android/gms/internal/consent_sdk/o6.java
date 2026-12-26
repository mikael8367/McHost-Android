package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o6 extends q5 {
    private static final o6 zzb;
    private long zzd;
    private int zze;

    static {
        o6 o6Var = new o6();
        zzb = o6Var;
        q5.l(o6.class, o6Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j6(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i10 == 3) {
            return new o6();
        }
        if (i10 == 4) {
            return new d5(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
