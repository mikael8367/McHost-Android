package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e5 extends q5 {
    private static final e5 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private s5 zzg = r5.f16078e;

    static {
        e5 e5Var = new e5();
        zzb = e5Var;
        q5.l(e5.class, e5Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            m4 m4Var = m4.L;
            return new j6(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ࠬ\u0003᠌\u0001", new Object[]{"zzd", "zze", "zzg", m4Var, "zzf", m4Var});
        }
        if (i10 == 3) {
            return new e5();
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
