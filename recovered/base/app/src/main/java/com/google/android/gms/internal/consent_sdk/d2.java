package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends q5 {
    private static final d2 zzb;
    private int zzd;
    private String zze = "";

    static {
        d2 d2Var = new d2();
        zzb = d2Var;
        q5.l(d2.class, d2Var);
    }

    public static b2 m() {
        return (b2) zzb.g();
    }

    public static /* synthetic */ void n(d2 d2Var) {
        d2Var.zzd |= 1;
        d2Var.zze = "4.0.0";
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j6(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i10 == 3) {
            return new d2();
        }
        if (i10 == 4) {
            return new b2(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
