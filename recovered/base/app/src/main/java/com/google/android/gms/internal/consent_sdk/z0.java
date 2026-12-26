package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends q5 {
    private static final z0 zzb;
    private int zzd;
    private int zze;
    private y0 zzf;

    static {
        z0 z0Var = new z0();
        zzb = z0Var;
        q5.l(z0.class, z0Var);
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j6(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", u0.f16094d, "zzf"});
        }
        if (i10 == 3) {
            return new z0();
        }
        if (i10 == 4) {
            return new v0(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
